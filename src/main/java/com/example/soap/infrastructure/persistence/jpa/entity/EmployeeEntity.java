package com.example.soap.infrastructure.persistence.jpa.entity;

import com.example.soap.domain.model.Employee;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "empleados")
public class EmployeeEntity {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false)
    private String nombres;
    
    @Column(nullable = false)
    private String apellidos;
    
    @Column(name = "tipo_documento", nullable = false)
    private String tipoDocumento;
    
    @Column(name = "numero_documento", nullable = false, unique = true)
    private String numeroDocumento;
    
    @Column(name = "fecha_nacimiento", nullable = false)
    private LocalDate fechaNacimiento;
    
    @Column(name = "fecha_vinculacion_compania", nullable = false)
    private LocalDate fechaVinculacionCompania;
    
    @Column(nullable = false)
    private String cargo;
    
    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal salario;
    
    public static EmployeeEntity fromDomain(Employee employee) {
        return EmployeeEntity.builder()
                .id(employee.getId())
                .nombres(employee.getNombres())
                .apellidos(employee.getApellidos())
                .tipoDocumento(employee.getTipoDocumento())
                .numeroDocumento(employee.getNumeroDocumento())
                .fechaNacimiento(employee.getFechaNacimiento())
                .fechaVinculacionCompania(employee.getFechaVinculacionCompania())
                .cargo(employee.getCargo())
                .salario(employee.getSalario())
                .build();
    }
    
    public Employee toDomain() {
        return Employee.builder()
                .id(this.id)
                .nombres(this.nombres)
                .apellidos(this.apellidos)
                .tipoDocumento(this.tipoDocumento)
                .numeroDocumento(this.numeroDocumento)
                .fechaNacimiento(this.fechaNacimiento)
                .fechaVinculacionCompania(this.fechaVinculacionCompania)
                .cargo(this.cargo)
                .salario(this.salario)
                .build();
    }
}
