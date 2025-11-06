package com.hitachinavigator.springboot_h2_jpa.repository;

import com.hitachinavigator.springboot_h2_jpa.models.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository("h2")
public interface EMSRepository extends JpaRepository<Employee, UUID> {
}
