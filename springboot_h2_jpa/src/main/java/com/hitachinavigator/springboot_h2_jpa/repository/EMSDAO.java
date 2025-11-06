package com.hitachinavigator.springboot_h2_jpa.repository;

import com.hitachinavigator.springboot_h2_jpa.models.Employee;
import org.springframework.http.ResponseEntity;

import java.util.List;
import java.util.UUID;

public interface EMSDAO {
    ResponseEntity<String> addNewEmployee(Employee employee);

    ResponseEntity<List<Employee>> viewAllEmployees();

    ResponseEntity<Employee> viewEmployeebyID(UUID id);

    ResponseEntity<String> updateEmployeeRecords(UUID id, Employee newRecord);

    ResponseEntity<String> deleteEmplyeeByID(UUID id);
}
