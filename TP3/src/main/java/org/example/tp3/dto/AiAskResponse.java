package org.example.tp3.dto;


public record AiAskResponse(
        String message,
        long conversationId
) {}