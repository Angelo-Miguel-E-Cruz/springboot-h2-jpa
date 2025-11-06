package com.hitachinavigator.springboot_h2_jpa.controllers;

import com.hitachinavigator.springboot_h2_jpa.models.Employee;
import com.hitachinavigator.springboot_h2_jpa.services.EMSServices;
import jakarta.annotation.Nonnull;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class EMSController {
    private final EMSServices emsServices;

    @Autowired
    public EMSController(EMSServices emsServices) {
        this.emsServices = emsServices;
    }

    @PostMapping("/add")
    public ResponseEntity<String> addEmployee(@Valid @Nonnull @RequestBody Employee employee){
        return emsServices.addEmployee(employee);
    }
}
