package com.example.soap.domain.service;

import com.example.soap.domain.model.Employee;

public interface EmployeeService {
    Employee createEmployee(Employee employee);
    Employee getEmployeeById(Long id);
}
