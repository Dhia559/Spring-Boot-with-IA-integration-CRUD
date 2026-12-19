package org.example.tp3.dto;



public record UsageRequest(
        long engineerId,
        long modelId,
        int inputTokens,
        int  outputTokens,
        String purpose


) { }