package com.hitachinavigator.springboot_h2_jpa.repository;

import com.hitachinavigator.springboot_h2_jpa.dto.EmployeeDTO;
import com.hitachinavigator.springboot_h2_jpa.models.Employee;
import org.springframework.http.ResponseEntity;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface EMSDAO {
    ResponseEntity<String> addNewEmployee(Employee employee);

    ResponseEntity<List<Employee>> viewAllEmployees();

    ResponseEntity<Employee> viewEmployeebyID(UUID id);

    Optional<Employee> findEmployeeByID(UUID id);

    ResponseEntity<String> updateEmployeeRecords(UUID id, EmployeeDTO newRecord);

    ResponseEntity<String> deleteEmployeeByID(UUID id);
}
