package org.example.tp3.service;

import org.example.tp3.repository.LlmModelRepository;
import org.example.tp3.dto.ModelResponse;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ModelService {

    private final LlmModelRepository repository;

    public ModelService(LlmModelRepository repository) {
        this.repository = repository;
    }

    public List<ModelResponse> getAllModels() {
        return repository.findAll()
                .stream()
                .map(model -> new ModelResponse(
                        model.getId(),
                        model.getProvider(),
                        model.getModelName(),
                        model.getActive()
                ))
                .toList();
    }
}