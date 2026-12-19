package org.example.tp3.model;


import jakarta.persistence.*;

@Entity
@Table(name = "llm_models")
public class LlmModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id ;

    @Column(name = "provider")
    private String provider ;

    @Column(name = "model_name")
    private String modelName ;

    @Column(name = "monthly_token_limit")
    private String monthlyTtokenLimit ;

    @Column(name = "active")
    private Boolean active ;

    public String getProvider() {
        return provider;
    }

    public void setProvider(String provider) {
        this.provider = provider;
    }

    public String getModelName() {
        return modelName;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public void setModelName(String modelName) {
        this.modelName = modelName;
    }

    public String getMonthlyTtokenLimit() {
        return monthlyTtokenLimit;
    }

    public void setMonthlyTtokenLimit(String monthlyTtokenLimit) {
        this.monthlyTtokenLimit = monthlyTtokenLimit;
    }

    public Boolean getActive() {
        return active;
    }

    public void setActive(Boolean active) {
        this.active = active;
    }

    public boolean isActive() {
        return active ;
    }
}
