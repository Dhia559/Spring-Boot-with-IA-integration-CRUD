package org.example.tp3.dto;

import java.time.LocalDateTime;

public record UsageResponse (
    long id ,
    int inputTokens,
    int outputTokens,
    String engineerName,
    String modelName,
    String purpose,
    LocalDateTime date

){}
