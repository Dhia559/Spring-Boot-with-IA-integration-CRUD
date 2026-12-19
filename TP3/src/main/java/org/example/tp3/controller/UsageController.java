package org.example.tp3.controller;


import org.example.tp3.dto.UsageRequest;
import org.example.tp3.dto.UsageResponse;
import org.example.tp3.model.UsageLog;
import org.example.tp3.service.UsageService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/usages")
public class UsageController  {

    private final UsageService service;
    public UsageController(UsageService service){

        this.service = service;
    }
    @GetMapping
    public List<UsageResponse> getAllUsages(){
     return service.getAllUsages();
    }

    @PostMapping
    public ResponseEntity postUsage(@RequestBody UsageRequest request){
        long engineerId = request.engineerId();
        long modelId = request.modelId();
        int inputTokens = request.inputTokens();
        int  outputTokens= request.outputTokens();
        service.recordUsage(engineerId, modelId, inputTokens, outputTokens, request.purpose());
        return ResponseEntity.status(HttpStatus.CREATED).body(request);
    }





}
