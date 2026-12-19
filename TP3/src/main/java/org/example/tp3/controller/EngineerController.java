package org.example.tp3.controller;

import org.example.tp3.dto.EngineerResponse;
import org.example.tp3.dto.QuotaResponse;
import org.example.tp3.model.Engineer;
import org.example.tp3.service.EngineerService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/engineers")
public class EngineerController {

    private final EngineerService service;
    public EngineerController(EngineerService service) {
        this.service = service;
    }

    @GetMapping
    public List<Engineer> getAll() {
        return service.getAllEngineers(); // par defaut va etre convertit a JSON
    }
    @GetMapping("/{id}/quota")
    public QuotaResponse getQuota(@PathVariable("id") long id){
        return service.getQuota(id);
    }
}
