package org.example.tp3.model;

import jakarta.persistence.*;

@Entity
@Table(name = "engineer_models")
public class EngineerModels {
    @Id
    @ManyToOne
    @JoinColumn(name = "engineer_id")
    private Engineer engineer ;

    @Id
    @ManyToOne
    @JoinColumn(name = "model_id")
    private LlmModel model ;

    public LlmModel getModel() {
        return model;
    }

    public void setModel(LlmModel model) {
        this.model = model;
    }

    public Engineer getEngineer() {
        return engineer;
    }

    public void setEngineer(Engineer engineer) {
        this.engineer = engineer;
    }
}
