package com.hitachinavigator.springboot_h2_jpa.services;

import com.hitachinavigator.springboot_h2_jpa.models.Employee;
import com.hitachinavigator.springboot_h2_jpa.repository.EMSDataAccessServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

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
}
