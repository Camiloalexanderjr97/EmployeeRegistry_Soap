package com.example.soap.infrastructure.persistence.jpa;

import com.example.soap.domain.model.Employee;
import com.example.soap.domain.repository.EmployeeRepository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface JpaEmployeeRepository extends JpaRepository<Employee, Long>, EmployeeRepository {
    
    @Override
    default Employee save(Employee employee) {
        return saveAndFlush(employee);
    }
    
    @Override
    default Optional<Employee> findById(Long id) {
        return findById(id);
    }
    
    @Override
    default boolean existsByNumeroDocumento(String numeroDocumento) {
        return countByNumeroDocumento(numeroDocumento) > 0;
    }
    
    long countByNumeroDocumento(String numeroDocumento);
}
