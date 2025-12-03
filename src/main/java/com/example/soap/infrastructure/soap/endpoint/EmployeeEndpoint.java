package com.example.soap.infrastructure.soap.endpoint;

import com.example.soap.domain.model.Employee;
import com.example.soap.domain.service.EmployeeService;
import com.example.soap.application.dto.EmployeeRequest;
import com.example.soap.application.dto.EmployeeResponse;
import com.example.soap.infrastructure.soap.mapper.EmployeeMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.ws.server.endpoint.annotation.Endpoint;
import org.springframework.ws.server.endpoint.annotation.PayloadRoot;
import org.springframework.ws.server.endpoint.annotation.RequestPayload;
import org.springframework.ws.server.endpoint.annotation.ResponsePayload;

@Endpoint
@RequiredArgsConstructor
public class EmployeeEndpoint {

    private static final String NAMESPACE_URI = "http://example.com/empleado-ws";

    private final EmployeeService employeeService;
    private final EmployeeMapper employeeMapper;

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "createEmployeeRequest")
    @ResponsePayload
    public EmployeeResponse createEmployee(@RequestPayload EmployeeRequest request) {
        try {
            // Validate request
            if (request == null) {
                throw new IllegalArgumentException("La solicitud no puede ser nula");
            }

            // Map and save employee
            Employee employee = employeeMapper.toDomain(request);
            Employee createdEmployee = employeeService.createEmployee(employee);

            // Create and return response
            EmployeeResponse response = employeeMapper.toResponse(createdEmployee);
            response.setMensaje("Empleado creado exitosamente");

            return response;
        } catch (Exception e) {
            // Log the error
            System.err.println("Error al crear empleado: " + e.getMessage());
            e.printStackTrace();

            // Create error response
            EmployeeResponse errorResponse = new EmployeeResponse();
            errorResponse.setMensaje("Error al procesar la solicitud: " + e.getMessage());
            return errorResponse;
        }
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "getEmployeeRequest")
    @ResponsePayload
    public EmployeeResponse getEmployee(@RequestPayload Long employeeId) {
        try {
            if (employeeId == null) {
                throw new IllegalArgumentException("El ID del empleado no puede ser nulo");
            }
            
            Employee employee = employeeService.getEmployeeById(employeeId);
            
            EmployeeResponse response = employeeMapper.toResponse(employee);
            response.setMensaje("Empleado encontrado exitosamente");
            
            return response;
        } catch (Exception e) {
            System.err.println("Error al obtener empleado: " + e.getMessage());
            e.printStackTrace();
            
            EmployeeResponse errorResponse = new EmployeeResponse();
            errorResponse.setMensaje("Error al obtener el empleado: " + e.getMessage());
            return errorResponse;
        }
    }
}
