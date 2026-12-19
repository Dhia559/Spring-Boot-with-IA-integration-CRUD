// Change these to match your Spring Boot controller mappings.
const API_BASE = "http://localhost:8080";
const API = {
  engineers: "/api/engineers",
  models: "/api/models",
  usages: "/api/usages",
  ask: "/api/ai/ask",
  askStream: "/api/ai/stream"
};

const $ = (id) => document.getElementById(id);

function value(obj, ...keys) {
  for (const key of keys) if (obj?.[key] !== undefined && obj?.[key] !== null) return obj[key];
  return "-";
}
function esc(text) {
  return String(text ?? "").replace(/[&<>"']/g, c => ({"&":"&amp;","<":"&lt;",">":"&gt;",'"':"&quot;","'":"&#39;"}[c]));
}
function dateValue(obj) {
  const raw = value(obj, "usedAt", "createdAt", "date", "timestamp");
  if (raw === "-") return raw;
  const d = new Date(raw);
  return Number.isNaN(d.getTime()) ? raw : d.toLocaleString();
}
function showMessage(text) {
  if ($("message")) $("message").textContent = text;
}
async function api(path, options = {}) {
  const response = await fetch(API_BASE + path, {
    ...options,
    headers: { "Content-Type": "application/json", ...(options.headers || {}) }
  });
  if (!response.ok) throw new Error(response.status + " " + (await response.text()));
  if (response.status === 204) return null;
  const type = response.headers.get("content-type") || "";
  return type.includes("application/json") ? response.json() : response.text();
}
async function getList(path) {
  const data = await api(path);
  return Array.isArray(data) ? data : (data.content || data.data || []);
}
function fill(id, rows, cols) {
  if ($(id)) $(id).innerHTML = rows || `<tr><td colspan="${cols}">No data</td></tr>`;
}

function usageRow(u) {
  return `<tr>
    <td>${esc(value(u, "engineerName", "engineerFullName", "engineer"))}</td>
    <td>${esc(value(u, "modelName", "model"))}</td>
    <td>${esc(value(u, "inputTokens", "input_tokens"))}</td>
    <td>${esc(value(u, "outputTokens", "output_tokens"))}</td>
    <td>${esc(value(u, "purpose"))}</td>
    <td>${esc(dateValue(u))}</td>
  </tr>`;
}

async function loadData() {
  try {
    if ($("engineers-body") || $("stat-engineers")) {
      const engineers = await getList(API.engineers);
      if ($("stat-engineers")) $("stat-engineers").textContent = engineers.length;
      fill("engineers-body", engineers.map(e => `<tr>
        <td>${esc(value(e, "fullName", "name"))}</td>
        <td>${esc(value(e, "team"))}</td>
        <td>${esc(value(e, "monthlyTokenLimit", "monthly_token_limit"))}</td>
        <td>${esc(value(e, "active"))}</td>
      </tr>`).join(""), 4);
    }
    if ($("models-body") || $("stat-models")) {
      const models = await getList(API.models);
      if ($("stat-models")) $("stat-models").textContent = models.length;
      fill("models-body", models.map(m => `<tr>
        <td>${esc(value(m, "name", "modelName", "model"))}</td>
        <td>${esc(value(m, "provider"))}</td>
        <td>${esc(value(m, "active"))}</td>
      </tr>`).join(""), 3);
    }
    if ($("usage-body") || $("recent-usage-body")) {
      const usages = await getList(API.usages);
      if ($("stat-usages")) $("stat-usages").textContent = usages.length;
      if ($("stat-tokens")) {
        let total = 0;
        for (const u of usages) {
          total += (Number(value(u, "inputTokens", "input_tokens")) || 0)
                 + (Number(value(u, "outputTokens", "output_tokens")) || 0);
        }
        $("stat-tokens").textContent = total;
      }
      fill("usage-body", usages.map(usageRow).join(""), 6);
      fill("recent-usage-body", usages.slice(-5).reverse().map(usageRow).join(""), 6);
    }
  } catch (err) {
    showMessage("Could not load data: " + err.message);
  }
}

// Usage form
if ($("usage-form")) {
  $("usage-form").addEventListener("submit", async e => {
    e.preventDefault();
    const f = new FormData(e.target);
    const payload = {
      engineerId: Number(f.get("engineerId")),
      modelId: Number(f.get("modelId")),
      inputTokens: Number(f.get("inputTokens")),
      outputTokens: Number(f.get("outputTokens")),
      purpose: f.get("purpose")
    };
    try {
      await api(API.usages, { method: "POST", body: JSON.stringify(payload) });
      $("usage-form-message").textContent = "Usage event recorded.";
      e.target.reset();
      loadData();
    } catch (err) {
      $("usage-form-message").textContent = "Could not record usage: " + err.message;
    }
  });
}

// Assistant chat
function addMessage(text, who) {
  const box = $("chat-messages");
  box.textContent += "\n" + who + ": " + text + "\n";
  box.scrollTop = box.scrollHeight;
}
if ($("chat-form")) {
  $("new-conversation").addEventListener("click", () => {
    $("conversation-id").value = String(Date.now());
  });
  $("chat-form").addEventListener("submit", async e => {
    e.preventDefault();
    const message = $("chat-input").value.trim();
    if (!message) return;
    const conversationId = $("conversation-id").value.trim() || "1";
    addMessage(message, "You");
    $("chat-input").value = "";
    $("send-btn").disabled = true;
    try {
      let answer = "";
      if ($("stream-toggle").checked) {
        const response = await fetch(API_BASE + API.askStream, {
          method: "POST",
          headers: { "Content-Type": "application/json" },
          body: JSON.stringify({ message, conversationId })
        });
        if (!response.ok || !response.body) throw new Error("Streaming failed: " + response.status);
        const reader = response.body.getReader();
        const decoder = new TextDecoder();
        let buffer = "";
        while (true) {
          const { value: chunk, done } = await reader.read();
          if (done) break;
          buffer += decoder.decode(chunk, { stream: true });
          const lines = buffer.split("\n");
          buffer = lines.pop() || "";
          for (const line of lines) {
            if (line.startsWith("data:")) {
              const cleaned = line.slice(5);
              if (cleaned !== "[DONE]") answer += cleaned;
            } else if (line) {
              answer += line;
            }
          }
        }
        answer += buffer;
      } else {
        const result = await api(API.ask, { method: "POST", body: JSON.stringify({ message, conversationId }) });
        answer = typeof result === "string" ? result : value(result, "message", "answer", "response", "content");
      }
      addMessage(answer || "(no text received)", "Assistant");
    } catch (err) {
      addMessage("Request failed: " + err.message + " (check API paths, port and CORS)", "Error");
    } finally {
      $("send-btn").disabled = false;
    }
  });
}

loadData();
