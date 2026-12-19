package org.example.tp3.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import org.hibernate.annotations.ManyToAny;
import org.springframework.jmx.export.annotation.ManagedAttribute;

import java.time.LocalDateTime;

@Entity
@Table(name = "usage_logs")
public class UsageLog {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id ;

    @Column(name = "input_tokens")
    private int inputTokens ;

    @Column(name = "output_tokens")
    private int outputTokens ;

    @Column(name = "purpose")
    private String purpose ;

    @Column(name = "used_at")
    private LocalDateTime used_at ;

    @ManyToOne
    @JoinColumn(name  = "model_id")
    private LlmModel llmModel ;

    @JsonIgnore
    @ManyToOne
    @JoinColumn(name  = "engineer_id")
    private Engineer engineer ;


    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public int getInputTokens() {
        return inputTokens;
    }

    public void setInputTokens(int inputTokens) {
        this.inputTokens = inputTokens;
    }

    public int getOutputTokens() {
        return outputTokens;
    }

    public void setOutputTokens(int outputTokens) {
        this.outputTokens = outputTokens;
    }

    public Engineer getEngineer() {
        return engineer;
    }

    public void setEngineer(Engineer engineer) {
        this.engineer = engineer;
    }

    public String getPurpose() {
        return purpose;
    }

    public void setPurpose(String purpose) {
        this.purpose = purpose;
    }

    public LocalDateTime  getUsed_at() {
        return used_at;
    }

    public void setUsed_at(LocalDateTime  used_at) {
        this.used_at = used_at;
    }

    public LlmModel getLlmModel() {
        return llmModel;
    }

    public void setLlmModel(LlmModel llmModel) {
        this.llmModel = llmModel;
    }


}
