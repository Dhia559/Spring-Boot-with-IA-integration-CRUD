package org.example.tp3.service;

import jakarta.transaction.Transactional;
import org.example.tp3.dto.UsageResponse;
import org.example.tp3.model.Engineer;
import org.example.tp3.model.LlmModel;
import org.example.tp3.model.UsageLog;
import org.example.tp3.repository.EngineerRepository;
import org.example.tp3.repository.LlmModelRepository;
import org.example.tp3.repository.UsageLogRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class UsageService {

    private final EngineerRepository engineerRepository;
    private final LlmModelRepository llmModelRepository;
    private final UsageLogRepository usageLogRepository;

    public UsageService(EngineerRepository engineerRepository, LlmModelRepository modelRepository,
                        UsageLogRepository usageLogRepository) {
        this.engineerRepository = engineerRepository;
        this.llmModelRepository = modelRepository;
        this.usageLogRepository = usageLogRepository;
    }
    @Transactional
    public UsageLog recordUsage(Long engineerId, Long modelId, int inputTokens, int outputTokens, String purpose) {

        Engineer engineer = engineerRepository.findById(engineerId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Engineer not found"
                ));

        LlmModel model = llmModelRepository.findById(modelId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Model not found"
                ));

        if (!engineer.isActive()) {
            throw new RuntimeException("Engineer is not active");
        }

        if (!model.isActive()) {
            throw new RuntimeException("Model is not active");
        }

        // 4. Verify non-negative tokens

        if (inputTokens < 0 || outputTokens < 0) {
            throw new IllegalArgumentException("Token quantities cannot be negative");
        }
        UsageLog log = new UsageLog();

        log.setEngineer(engineer);
        log.setLlmModel(model);
        log.setInputTokens(inputTokens);
        log.setOutputTokens(outputTokens);
        log.setPurpose(purpose);
        log.setUsed_at(LocalDateTime.now());

        // 6. Save
        return usageLogRepository.save(log);
    }

    public List<UsageResponse> getAllUsages(){
        return usageLogRepository.findAll()
                .stream()
                .map(usageLog -> new UsageResponse(
                        usageLog.getId(),
                        usageLog.getInputTokens(),
                        usageLog.getOutputTokens(),
                        usageLog.getEngineer().getFullName(),
                        usageLog.getLlmModel().getModelName(),
                        usageLog.getPurpose(),
                        usageLog.getUsed_at()

                        )

                ).toList();

    }

}
