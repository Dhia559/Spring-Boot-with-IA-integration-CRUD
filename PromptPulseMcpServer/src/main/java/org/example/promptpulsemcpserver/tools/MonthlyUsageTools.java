package org.example.promptpulsemcpserver.tools;

import org.example.promptpulsemcpserver.model.Engineer;
import org.example.promptpulsemcpserver.repository.EngineerRepository;
import org.example.promptpulsemcpserver.repository.UsageLogRepository;
import org.springframework.ai.mcp.annotation.McpTool;
import org.springframework.ai.mcp.annotation.McpToolParam;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Component
public class MonthlyUsageTools {

    private final EngineerRepository engineerRepository;
    private final UsageLogRepository usageLogRepository;

    public MonthlyUsageTools(
            EngineerRepository engineerRepository,
            UsageLogRepository usageLogRepository) {
        this.engineerRepository = engineerRepository;
        this.usageLogRepository = usageLogRepository;
    }

    @McpTool(
            name = "getMonthlyUsage",
            description = "Get the real monthly token usage, quota, "
                    + "remaining tokens and status for an engineer "
                    + "from the PromptPulse database"
    )
    public String getMonthlyUsage(
            @McpToolParam(
                    description = "Full name of the engineer",
                    required = true
            )
            String engineerName) {

        // 1. Find engineer
        Engineer engineer = engineerRepository
                .findByFullNameIgnoreCase(engineerName)
                .orElseThrow(() ->
                        new RuntimeException("Engineer not found"));

        // 2. Define current month
        LocalDate today = LocalDate.now();

        LocalDateTime startDate = today
                .withDayOfMonth(1)
                .atStartOfDay();

        LocalDateTime endDate = today
                .withDayOfMonth(1)
                .plusMonths(1)
                .atStartOfDay();

        // 3. Calculate consumed tokens
        long consumed = usageLogRepository.consumedTokensThisMonth(
                        engineer.getId(),
                        startDate,
                        endDate
                );

        // 4. Get quota
        long quota = engineer.getMonthlyTtokenLimit();

        // 5. Calculate remaining tokens
        long remaining = Math.max(0, quota - consumed);

        // 6. Determine status
        String status;

        if (!engineer.getActive()) {
            status = "INACTIVE";
        } else if (consumed >= quota) {
            status = "QUOTA_EXCEEDED";
        } else {
            status = "WITHIN_QUOTA";
        }

        // 7. Return result
        return "Engineer: " + engineer.getFullName()
                + "\nConsumed tokens: " + consumed
                + "\nMonthly quota: " + quota
                + "\nRemaining tokens: " + remaining
                + "\nStatus: " + status;
    }
}