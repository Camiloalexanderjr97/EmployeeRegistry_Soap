package com.example.soap.domain.repository;

import com.example.soap.domain.model.Employee;

import java.util.Optional;

public interface EmployeeRepository {
    Employee save(Employee employee);
    Optional<Employee> findById(Long id);
    boolean existsByNumeroDocumento(String numeroDocumento);
}
