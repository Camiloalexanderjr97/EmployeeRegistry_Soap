package com.example.soap.application.dto;

import com.example.soap.infrastructure.soap.adapter.LocalDateAdapter;
import jakarta.xml.bind.annotation.*;
import jakarta.xml.bind.annotation.adapters.XmlJavaTypeAdapter;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@XmlRootElement(name = "createEmployeeResponse", namespace = "http://example.com/empleado-ws")
@XmlType(name = "createEmployeeResponse", propOrder = {
    "id",
    "nombres",
    "apellidos",
    "tipoDocumento",
    "numeroDocumento",
    "fechaNacimiento",
    "fechaVinculacionCompania",
    "cargo",
    "salario",
    "mensaje"
})
@XmlAccessorType(XmlAccessType.FIELD)
public class EmployeeResponse {
    
    @XmlElement(required = true, namespace = "http://example.com/soap/employees")
    private Long id;
    
    @XmlElement(required = true, namespace = "http://example.com/soap/employees")
    private String nombres;
    
    @XmlElement(required = true, namespace = "http://example.com/soap/employees")
    private String apellidos;
    
    @XmlElement(name = "tipoDocumento", required = true, namespace = "http://example.com/soap/employees")
    private String tipoDocumento;
    
    @XmlElement(name = "numeroDocumento", required = true, namespace = "http://example.com/soap/employees")
    private String numeroDocumento;
    
    @XmlElement(name = "fechaNacimiento", required = true, namespace = "http://example.com/soap/employees")
    @XmlJavaTypeAdapter(LocalDateAdapter.class)
    @XmlSchemaType(name = "date")
    private LocalDate fechaNacimiento;
    
    @XmlElement(name = "fechaVinculacionCompania", required = true, namespace = "http://example.com/soap/employees")
    @XmlJavaTypeAdapter(LocalDateAdapter.class)
    @XmlSchemaType(name = "date")
    private LocalDate fechaVinculacionCompania;
    
    @XmlElement(required = true, namespace = "http://example.com/soap/employees")
    private String cargo;
    
    @XmlElement(required = true, namespace = "http://example.com/soap/employees")
    private BigDecimal salario;
    
    @XmlElement(required = true, namespace = "http://example.com/soap/employees")
    private String mensaje;
}
