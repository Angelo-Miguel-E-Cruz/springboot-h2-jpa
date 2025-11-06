package com.hitachinavigator.springboot_h2_jpa.models;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;

import java.util.UUID;

@Entity
public class Employee {
    @Id
    @GeneratedValue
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

    public Employee() {}

    public String getRole() {
        return role;
    }

    public String getName() {
        return name;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setRole(String role) {
        this.role = role;
    }
}
