package com.hitachinavigator.springboot_h2_jpa.repository;

import com.hitachinavigator.springboot_h2_jpa.models.Employee;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Repository("dao")
public class EMSDataAccessServices implements EMSDAO {
    private final List<Employee> employees = new ArrayList<>();

    @Override
    public ResponseEntity<String> addNewEmployee(Employee employee) {
        employees.add(new Employee(employee.getName(), employee.getRole()));
        return ResponseEntity.ok("Employee added successfully");
    }

    @Override
    public ResponseEntity<List<Employee>> viewAllEmployees() {
        if (employees.isEmpty()) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(employees);
    }

    @Override
    public ResponseEntity<Employee> viewEmployeebyID(UUID id) {
        var employee = employees.stream().filter(emp -> emp.getId().equals(id)).findFirst()
                        .orElse(null);

        if (employee == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(employee);
    }

    @Override
    public ResponseEntity<String> updateEmployeeRecords(UUID id, Employee newRecord) {
        return null;
    }

    @Override
    public ResponseEntity<String> deleteEmplyeeByID(UUID id) {
        return null;
    }
}
