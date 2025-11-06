package com.hitachinavigator.springboot_h2_jpa.services;

import com.hitachinavigator.springboot_h2_jpa.dto.EmployeeDTO;
import com.hitachinavigator.springboot_h2_jpa.models.Employee;
import com.hitachinavigator.springboot_h2_jpa.repository.EMSDataAccessServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class EMSServices {
    private final EMSDataAccessServices emsDataAccessServices;

    @Autowired
    public EMSServices(@Qualifier("dao") EMSDataAccessServices emsDataAccessServices) {
        this.emsDataAccessServices = emsDataAccessServices;
    }

    public ResponseEntity<String> addEmployee(Employee employee){
        return emsDataAccessServices.addNewEmployee(employee);
    }

    public ResponseEntity<List<Employee>> viewAllEmployees(){
        return emsDataAccessServices.viewAllEmployees();
    }

    public ResponseEntity<Employee> viewEmployeeByID(UUID id){
        return emsDataAccessServices.viewEmployeebyID(id);
    }

    public ResponseEntity<String> updateEmployeeRecords(UUID id, EmployeeDTO newRecord){
        return emsDataAccessServices.updateEmployeeRecords(id, newRecord);
    }

    public ResponseEntity<String> deleteEmployeeByID(UUID id){
        return emsDataAccessServices.deleteEmployeeByID(id);
    }
}
