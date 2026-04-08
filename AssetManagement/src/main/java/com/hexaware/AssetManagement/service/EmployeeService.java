package com.hexaware.AssetManagement.service;


import java.util.List;

import com.hexaware.AssetManagement.model.Employee;

public interface EmployeeService {

    Employee addEmployee(Employee emp);

    List<Employee> getAllEmployees();

    Employee getEmployeeById(Long id);

    Employee updateEmployee(Long id, Employee emp);

    void deleteEmployee(Long id);
}
