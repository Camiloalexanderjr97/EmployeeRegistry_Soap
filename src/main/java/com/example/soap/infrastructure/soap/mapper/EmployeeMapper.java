package com.example.soap.infrastructure.soap.mapper;

import com.example.soap.domain.model.Employee;
import com.example.soap.application.dto.EmployeeRequest;
import com.example.soap.application.dto.EmployeeResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;
import org.springframework.stereotype.Component;

@Mapper(componentModel = "spring")
public interface EmployeeMapper {
    
    EmployeeMapper INSTANCE = Mappers.getMapper(EmployeeMapper.class);

    @Mapping(target = "id", ignore = true)
    Employee toDomain(EmployeeRequest request);

    @Mapping(source = "id", target = "id")
    @Mapping(source = "nombres", target = "nombres")
    @Mapping(source = "apellidos", target = "apellidos")
    @Mapping(source = "tipoDocumento", target = "tipoDocumento")
    @Mapping(source = "numeroDocumento", target = "numeroDocumento")
    @Mapping(source = "fechaNacimiento", target = "fechaNacimiento")
    @Mapping(source = "fechaVinculacionCompania", target = "fechaVinculacionCompania")
    @Mapping(source = "cargo", target = "cargo")
    @Mapping(source = "salario", target = "salario")
    EmployeeResponse toResponse(Employee employee);
}
