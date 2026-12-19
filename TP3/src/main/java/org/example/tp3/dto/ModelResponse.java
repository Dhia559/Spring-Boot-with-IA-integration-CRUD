package org.example.tp3.dto;

public record ModelResponse(
        Long id,
        String provider,
        String modelName,
        Boolean active
) {}

