package com.example.soap.application.service;

import com.example.soap.domain.model.Employee;
import com.example.soap.domain.repository.EmployeeRepository;
import com.example.soap.domain.service.EmployeeService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository employeeRepository;

    @Override
    @Transactional
    public Employee createEmployee(Employee employee) {
        if (employeeRepository.existsByNumeroDocumento(employee.getNumeroDocumento())) {
            throw new IllegalArgumentException("Ya existe un empleado con el número de documento: " + employee.getNumeroDocumento());
        }
        return employeeRepository.save(employee);
    }

    @Override
    @Transactional(readOnly = true)
    public Employee getEmployeeById(Long id) {
        return employeeRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Empleado no encontrado con ID: " + id));
    }
}
