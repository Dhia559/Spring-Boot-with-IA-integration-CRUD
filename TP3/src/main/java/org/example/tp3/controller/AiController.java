package org.example.tp3.controller;

import org.example.tp3.dto.AiAskRequest;
import org.example.tp3.dto.AiAskResponse;
import org.example.tp3.service.AiAssistantService;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;

@RestController
@RequestMapping("/api/ai")
public class AiController {
    private final AiAssistantService service ;

    public AiController(AiAssistantService service) {
        this.service = service;
    }


    @PostMapping("/ask")
    public ResponseEntity<AiAskResponse> ask(@RequestBody AiAskRequest request  ) {
        return ResponseEntity.ok(service.ask(request.message(),request.conversationId()));
    }

    @PostMapping(value = "/stream", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public Flux<String> askSSE(@RequestParam String message , @RequestParam long  conversationId ) {
        return service.askSSE(
                message,
                conversationId
        );
    }
}
