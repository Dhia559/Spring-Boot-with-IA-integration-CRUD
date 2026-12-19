package org.example.tp3.dto;

public record QuotaResponse(
        long consumedTokens,
        long remainingQuota,
        double usagePercentage,
        String status
) {}
