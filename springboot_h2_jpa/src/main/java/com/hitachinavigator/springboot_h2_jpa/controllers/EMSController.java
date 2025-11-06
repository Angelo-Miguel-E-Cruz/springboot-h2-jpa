package com.hitachinavigator.springboot_h2_jpa.controllers;

import com.hitachinavigator.springboot_h2_jpa.dto.EmployeeDTO;
import com.hitachinavigator.springboot_h2_jpa.models.Employee;
import com.hitachinavigator.springboot_h2_jpa.services.EMSServices;
import jakarta.annotation.Nonnull;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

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

    @GetMapping
    public ResponseEntity<?> viewAllEmployees(@RequestParam(required = false, defaultValue = "") String sort){
        return emsServices.viewAllEmployees(sort);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> viewEmployeeByID(@PathVariable UUID id){
        return emsServices.viewEmployeeByID(id);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<String> updateEmployeeRecords(@PathVariable UUID id, @RequestBody EmployeeDTO newRecord){
        return emsServices.updateEmployeeRecords(id, newRecord);
    }

    @DeleteMapping("/remove/{id}")
    public ResponseEntity<String> deleteEmployeeByID(@PathVariable UUID id){
        return emsServices.deleteEmployeeByID(id);
    }
}
