package org.example.tp3.controller;

import org.example.tp3.dto.ModelResponse;
import org.example.tp3.service.ModelService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/models")
public class ModelController {

    private final ModelService service;

    public ModelController(ModelService service) {
        this.service = service;
    }

    @GetMapping
    public List<ModelResponse> getAll() {
        return service.getAllModels();
    }
}