package org.example.tp3.dto;

public record EngineerResponse(
        Long id,
        String fullName,
        String team,
        Integer monthlyTokenLimit,
        Boolean active
) {}
/**
A Java record is a special kind of class designed to hold data.

It automatically generates:
        - A constructor.
        - Getters (named after the attributes, not getX()).
        - equals() and hashCode().
        - toString().
 **/