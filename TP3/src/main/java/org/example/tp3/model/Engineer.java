package org.example.tp3.model;


import jakarta.persistence.*;
import org.springframework.web.bind.annotation.Mapping;

import java.util.List;

@Entity
@Table(name = "engineers")
public class Engineer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id ;

    @Column(name = "full_name")
    private String fullName ;

    @Column(name = "team")
    private String team ;

    @Column(name = "monthly_token_limit")
    private Long monthlyTokenLimit ;

    @Column(name = "active")
    private Boolean active ;

    @OneToMany(mappedBy = "engineer")
    private List<UsageLog> usageLogs ;


    public boolean isActive() {
        return active ;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getTeam() {
        return team;
    }

    public void setTeam(String team) {
        this.team = team;
    }

    public Boolean getActive() {
        return active;
    }

    public void setActive(Boolean active) {
        this.active = active;
    }

    public List<UsageLog> getUsageLogs() {
        return usageLogs;
    }

    public void setUsageLogs(List<UsageLog> usageLogs) {
        this.usageLogs = usageLogs;
    }

    public Long getMonthlyTokenLimit() {
        return monthlyTokenLimit;
    }

    public void setMonthlyTokenLimit(Long monthlyTokenLimit) {
        this.monthlyTokenLimit = monthlyTokenLimit;
    }
}
