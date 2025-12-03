package com.example.soap.application.dto;

import com.example.soap.infrastructure.soap.adapter.LocalDateAdapter;
import jakarta.validation.constraints.*;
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
@XmlRootElement(name = "createEmployeeRequest", namespace = "http://example.com/empleado-ws")
@XmlType(name = "createEmployeeRequest", propOrder = {
    "nombres",
    "apellidos",
    "tipoDocumento",
    "numeroDocumento",
    "fechaNacimiento",
    "fechaVinculacionCompania",
    "cargo",
    "salario"
})
@XmlAccessorType(XmlAccessType.FIELD)
public class EmployeeRequest {
    
    @NotBlank(message = "El nombre es obligatorio")
    @Size(max = 100, message = "El nombre no puede tener más de 100 caracteres")
    @XmlElement(name = "nombres", namespace = "http://example.com/empleado-ws", required = true)
    private String nombres;
    
    @NotBlank(message = "Los apellidos son obligatorios")
    @Size(max = 100, message = "Los apellidos no pueden tener más de 100 caracteres")
    @XmlElement(name = "apellidos", namespace = "http://example.com/empleado-ws", required = true)
    private String apellidos;
    
    @NotBlank(message = "El tipo de documento es obligatorio")
    @Size(max = 20, message = "El tipo de documento no puede tener más de 20 caracteres")
    @XmlElement(name = "tipoDocumento", required = true, namespace = "http://example.com/empleado-ws")
    private String tipoDocumento;
    
    @NotBlank(message = "El número de documento es obligatorio")
    @Size(max = 20, message = "El número de documento no puede tener más de 20 caracteres")
    @XmlElement(name = "numeroDocumento", required = true, namespace = "http://example.com/empleado-ws")
    private String numeroDocumento;
    
    @NotNull(message = "La fecha de nacimiento es obligatoria")
    @Past(message = "La fecha de nacimiento debe ser una fecha pasada")
    @XmlElement(name = "fechaNacimiento", required = true, namespace = "http://example.com/empleado-ws")
    @XmlJavaTypeAdapter(LocalDateAdapter.class)
    @XmlSchemaType(name = "date")
    private LocalDate fechaNacimiento;
    
    @NotNull(message = "La fecha de vinculación es obligatoria")
    @PastOrPresent(message = "La fecha de vinculación debe ser hoy o una fecha pasada")
    @XmlElement(name = "fechaVinculacionCompania", required = true, namespace = "http://example.com/empleado-ws")
    @XmlJavaTypeAdapter(LocalDateAdapter.class)
    @XmlSchemaType(name = "date")
    private LocalDate fechaVinculacionCompania;
    
    @NotBlank(message = "El cargo es obligatorio")
    @Size(max = 100, message = "El cargo no puede tener más de 100 caracteres")
    @XmlElement(required = true, namespace = "http://example.com/empleado-ws")
    private String cargo;
    
    @NotNull(message = "El salario es obligatorio")
    @DecimalMin(value = "0.0", inclusive = false, message = "El salario debe ser mayor a 0")
    @XmlElement(required = true, namespace = "http://example.com/empleado-ws")
    private BigDecimal salario;
}
