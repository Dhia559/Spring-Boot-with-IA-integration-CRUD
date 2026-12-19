package org.example.tp3.dto;

public record AiAskRequest(
        String message ,
        Long conversationId
) {}