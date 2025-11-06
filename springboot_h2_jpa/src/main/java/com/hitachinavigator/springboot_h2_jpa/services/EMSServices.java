package com.hitachinavigator.springboot_h2_jpa.services;

import com.hitachinavigator.springboot_h2_jpa.dto.EmployeeDTO;
import com.hitachinavigator.springboot_h2_jpa.models.Employee;
import com.hitachinavigator.springboot_h2_jpa.repository.EMSRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;

@Service
public class EMSServices {

    private final EMSRepository emsRepository;

    @Autowired
    public EMSServices(@Qualifier("h2") EMSRepository emsRepository) {
        this.emsRepository = emsRepository;
    }

    public ResponseEntity<String> addEmployee(Employee employee){
        emsRepository.save(employee);
        return ResponseEntity.ok("Employee added successfully!");
    }

    public ResponseEntity<?> viewAllEmployees(String sort) {
        List<Employee> employees;

        if (Set.of("name", "role").contains(sort))
            employees = emsRepository.findAll(Sort.by(sort));
        else
            employees =  emsRepository.findAll();

        if (employees.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("No employees found.");
        }

        return ResponseEntity.ok(employees);
    }

    public ResponseEntity<?> viewEmployeeByID(UUID id){
        var employee = emsRepository.findById(id).orElse(null);

        if (employee == null) return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Employee not found.");
        return new ResponseEntity<>(employee, HttpStatus.OK);
    }

    public ResponseEntity<String> updateEmployeeRecords(UUID id, EmployeeDTO newRecord){
        Optional<Employee> oldRecord = emsRepository.findById(id);

        if (oldRecord.isEmpty()){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Employee not found.");
        }

        Employee newEmployee = oldRecord.get();

        if (newRecord.getName() != null && !newRecord.getName().isBlank())
            newEmployee.setName(newRecord.getName());

        if (newRecord.getRole() != null && !newRecord.getRole().isBlank())
            newEmployee.setRole(newRecord.getRole());

        emsRepository.save(newEmployee);

        return ResponseEntity.ok("Employee record updated successfully!");
    }

    public ResponseEntity<String> deleteEmployeeByID(UUID id){
        Optional<Employee> oldRecord = emsRepository.findById(id);

        if (oldRecord.isEmpty()){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Employee not found.");
        }

        emsRepository.deleteById(id);
        return ResponseEntity.ok("Employee deleted successfully!");
    }
}
