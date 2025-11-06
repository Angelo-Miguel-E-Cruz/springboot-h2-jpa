package com.hitachinavigator.springboot_h2_jpa.models;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotBlank;

import java.util.UUID;

public class Employee {
    private UUID id;
    @NotBlank
    private String name;
    @NotBlank
    private String role;

    public Employee(UUID id,
                    @JsonProperty("name") String name,
                    @JsonProperty("role") String role){
        this.id = id;
        this.name = name;
        this.role = role;
    }

    public String getRole() {
        return role;
    }

    public String getName() {
        return name;
    }

    public UUID getId() {
        return id;
    }
}
