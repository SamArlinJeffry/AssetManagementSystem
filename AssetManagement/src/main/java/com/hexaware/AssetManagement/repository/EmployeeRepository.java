package com.hexaware.AssetManagement.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.hexaware.AssetManagement.model.Employee;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {
}