package com.hitachinavigator.springboot_h2_jpa.repository;

import com.hitachinavigator.springboot_h2_jpa.dto.EmployeeDTO;
import com.hitachinavigator.springboot_h2_jpa.models.Employee;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository("dao")
public class EMSDataAccessServices implements EMSDAO {
    private final List<Employee> employees = new ArrayList<>();

    @Override
    public ResponseEntity<String> addNewEmployee(Employee employee) {
        employees.add(new Employee(UUID.randomUUID(), employee.getName(), employee.getRole()));
        return ResponseEntity.ok("Employee added successfully");
    }

    @Override
    public ResponseEntity<List<Employee>> viewAllEmployees() {
        if (employees.isEmpty()) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(employees);
    }

    @Override
    public Optional<Employee> findEmployeeByID(UUID id) {
        return employees.stream().filter(employee -> employee.getId().equals(id)).findFirst();
    }

    @Override
    public ResponseEntity<Employee> viewEmployeebyID(UUID id) {
        var employee = findEmployeeByID(id).orElse(null);

        if (employee == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(employee);
    }

    @Override
    public ResponseEntity<String> updateEmployeeRecords(UUID id, EmployeeDTO newRecord) {
        Optional<Employee> foundEmployee = findEmployeeByID(id);

        if (foundEmployee.isPresent()){
            Employee employee = foundEmployee.get();
            int updateIdx = employees.indexOf(employee);
            if (updateIdx >= 0){
                if (newRecord.getName() == null || newRecord.getName().isBlank())
                    employees.set(updateIdx, new Employee(id, employee.getName(), newRecord.getRole()));

                else if (newRecord.getRole() == null || newRecord.getRole().isBlank())
                    employees.set(updateIdx, new Employee(id, newRecord.getName(), employee.getRole()));

                else
                    employees.set(updateIdx, new Employee(id, newRecord.getName(), newRecord.getRole()));

                return ResponseEntity.ok("Employee record changed successfully!");
            } else return new ResponseEntity<>("Employee not in database.", HttpStatus.NOT_FOUND);

        } else return new ResponseEntity<>("Unknown error occurred.", HttpStatus.BAD_REQUEST);
    }

    @Override
    public ResponseEntity<String> deleteEmployeeByID(UUID id) {
        Optional<Employee> foundEmployee = findEmployeeByID(id);

        if (foundEmployee.isPresent()){
            Employee employee = foundEmployee.get();
            int updateIdx = employees.indexOf(employee);
            if (updateIdx >= 0){
                employees.remove(updateIdx);
                return ResponseEntity.ok("Employee deleted successfully!");
            } else return new ResponseEntity<>("Employee not in database.", HttpStatus.NOT_FOUND);
        } else return new ResponseEntity<>("Unknown error occurred.", HttpStatus.BAD_REQUEST);
    }
}
