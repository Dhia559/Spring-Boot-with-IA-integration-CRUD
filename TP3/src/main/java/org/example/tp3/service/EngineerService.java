package org.example.tp3.service;

import org.example.tp3.dto.QuotaResponse;
import org.example.tp3.dto.UsageRequest;
import org.example.tp3.model.Engineer;
import org.example.tp3.model.LlmModel;
import org.example.tp3.model.UsageLog;
import org.example.tp3.repository.EngineerRepository;
import org.example.tp3.repository.UsageLogRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import static java.util.stream.Collectors.toList;

@Service
public class EngineerService {

    private final EngineerRepository engineerRepository;
    private final UsageLogRepository usageRepository;

    public EngineerService(EngineerRepository ER, UsageLogRepository usageRepository){
        engineerRepository = ER ;
        this.usageRepository = usageRepository;
    }

    public List<Engineer> getAllEngineers(){
        return engineerRepository.findAll();
    }
    public QuotaResponse getQuota(long engineerId) {

        Engineer engineer = engineerRepository.findById(engineerId)
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "Engineer not found"
                        ));

        LocalDateTime startOfMonth = LocalDate.now()
                .withDayOfMonth(1)
                .atStartOfDay();

        LocalDateTime startOfNextMonth = startOfMonth.plusMonths(1);

        long consumed = usageRepository.consumedTokensThisMonth(
                engineerId, startOfMonth, startOfNextMonth
        );

        Long limit = engineer.getMonthlyTokenLimit();
        long tokenLimit = limit == null ? 0 : limit;

        double percentage = tokenLimit == 0
                ? 0
                : (double) consumed * 100 / tokenLimit;

        String status;

        if (percentage >= 100) {
            status = "QUOTA REACHED";
        } else if (percentage >= 80) {
            status = "NEAR LIMIT";
        } else {
            status = "NORMAL";
        }

        return new QuotaResponse(
                consumed,
                Math.max(0, tokenLimit - consumed),
                percentage,
                status
        );
    }
}
