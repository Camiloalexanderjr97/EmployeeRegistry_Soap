package com.example.soap.infrastructure.rest;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/docs")
@Tag(name = "Documentación", description = "Documentación de la API SOAP")
public class ApiDocumentationController {

    @GetMapping("/soap")
    @Operation(summary = "Documentación del Servicio SOAP")
    public ResponseEntity<String> getSoapDocumentation() {
        String documentation = """
                <h2>Documentación del Servicio SOAP de Gestión de Empleados</h2>
                
                <h3>Endpoint del Servicio SOAP</h3>
                <p><strong>URL:</strong> http://localhost:8080/ws</p>
                <p><strong>WSDL:</strong> <a href="/ws/employees.wsdl">/ws/employees.wsdl</a></p>
                
                <h3>Operaciones Disponibles</h3>
                
                <h4>1. Crear Empleado</h4>
                <p><strong>Operación SOAP:</strong> createEmployeeRequest</p>
                <p><strong>Ejemplo de solicitud:</strong></p>
                <pre>
                &lt;soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/"
                                  xmlns:emp="http://example.com/soap/employees"&gt;
                   &lt;soapenv:Header/&gt;
                   &lt;soapenv:Body&gt;
                      &lt;emp:createEmployeeRequest&gt;
                         &lt;emp:nombres&gt;Juan&lt;/emp:nombres&gt;
                         &lt;emp:apellidos&gt;Perez&lt;/emp:apellidos&gt;
                         &lt;emp:tipoDocumento&gt;DNI&lt;/emp:tipoDocumento&gt;
                         &lt;emp:numeroDocumento&gt;12345678&lt;/emp:numeroDocumento&gt;
                         &lt;emp:fechaNacimiento&gt;1990-01-01&lt;/emp:fechaNacimiento&gt;
                         &lt;emp:fechaVinculacionCompania&gt;2023-01-15&lt;/emp:fechaVinculacionCompania&gt;
                         &lt;emp:cargo&gt;Desarrollador&lt;/emp:cargo&gt;
                         &lt;emp:salario&gt;3000.00&lt;/emp:salario&gt;
                      &lt;/emp:createEmployeeRequest&gt;
                   &lt;/soapenv:Body&gt;
                &lt;/soapenv:Envelope&gt;
                </pre>
                
                <h4>2. Obtener Empleado por ID</h4>
                <p><strong>Operación SOAP:</strong> getEmployeeRequest</p>
                <p><strong>Ejemplo de solicitud:</strong></p>
                <pre>
                &lt;soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/"
                                  xmlns:emp="http://example.com/soap/employees"&gt;
                   &lt;soapenv:Header/&gt;
                   &lt;soapenv:Body&gt;
                      &lt;emp:getEmployeeRequest&gt;
                         &lt;emp:id&gt;1&lt;/emp:id&gt;
                      &lt;/emp:getEmployeeRequest&gt;
                   &lt;/soapenv:Body&gt;
                &lt;/soapenv:Envelope&gt;
                </pre>
                
                <h3>Pruebas con Postman</h3>
                <p>Para probar el servicio SOAP con Postman:</p>
                <ol>
                    <li>Crea una nueva solicitud en Postman</li>
                    <li>Selecciona el método POST</li>
                    <li>Ingresa la URL: http://localhost:8080/ws</li>
                    <li>En la pestaña Headers, agrega: <code>Content-Type: text/xml</code></li>
                    <li>En la pestaña Body, selecciona "raw" y luego "XML"</li>
                    <li>Copia y pega uno de los ejemplos de solicitud anteriores</li>
                    <li>Haz clic en "Send"</li>
                </ol>
                
                <h3>Documentación Swagger</h3>
                <p>Para ver la documentación interactiva de la API REST:</p>
                <ul>
                    <li><a href="/swagger-ui.html" target="_blank">UI de Swagger</a></li>
                    <li><a href="/v3/api-docs" target="_blank">Especificación OpenAPI (JSON)</a></li>
                </ul>
                
                <h3>Documentación WSDL</h3>
                <p>El WSDL del servicio está disponible en: <a href="/ws/employees.wsdl" target="_blank">/ws/employees.wsdl</a></p>
                
                <h3>Ejemplo de Respuesta Exitosa</h3>
                <pre>
                &lt;SOAP-ENV:Envelope xmlns:SOAP-ENV="http://schemas.xmlsoap.org/soap/envelope/"&gt;
                   &lt;SOAP-ENV:Header/&gt;
                   &lt;SOAP-ENV:Body&gt;
                      &lt;ns2:createEmployeeResponse xmlns:ns2="http://example.com/soap/employees"&gt;
                         &lt;id&gt;1&lt;/id&gt;
                         &lt;nombres&gt;Juan&lt;/nombres&gt;
                         &lt;apellidos&gt;Perez&lt;/apellidos&gt;
                         &lt;tipoDocumento&gt;DNI&lt;/tipoDocumento&gt;
                         &lt;numeroDocumento&gt;12345678&lt;/numeroDocumento&gt;
                         &lt;fechaNacimiento&gt;1990-01-01&lt;/fechaNacimiento&gt;
                         &lt;fechaVinculacionCompania&gt;2023-01-15&lt;/fechaVinculacionCompania&gt;
                         &lt;cargo&gt;Desarrollador&lt;/cargo&gt;
                         &lt;salario&gt;3000.00&lt;/salario&gt;
                         &lt;mensaje&gt;Empleado creado exitosamente&lt;/mensaje&gt;
                      &lt;/ns2:createEmployeeResponse&gt;
                   &lt;/SOAP-ENV:Body&gt;
                &lt;/SOAP-ENV:Envelope&gt;
                </pre>
                
                <h3>Errores Comunes</h3>
                <table border="1" cellpadding="5" cellspacing="0">
                    <tr>
                        <th>Código de Error</th>
                        <th>Descripción</th>
                    </tr>
                    <tr>
                        <td>400</td>
                        <td>Solicitud mal formada o datos inválidos</td>
                    </tr>
                    <tr>
                        <td>404</td>
                        <td>Recurso no encontrado</td>
                    </tr>
                    <tr>
                        <td>500</td>
                        <td>Error interno del servidor</td>
                    </tr>
                </table>
                
                <h3>Contacto</h3>
                <p>Para soporte técnico, contacte a: soporte@empresa.com</p>
                
                <p style="margin-top: 20px; font-size: 0.9em; color: #666;">
                    Última actualización: Diciembre 2023
                </p>
                
                <style>
                    body { font-family: Arial, sans-serif; line-height: 1.6; margin: 20px; }
                    pre { 
                        background-color: #f5f5f5; 
                        padding: 10px; 
                        border-radius: 4px; 
                        overflow-x: auto;
                    }
                    code { 
                        font-family: 'Courier New', monospace; 
                        background-color: #f0f0f0; 
                        padding: 2px 4px; 
                        border-radius: 3px; 
                    }
                    h3 { margin-top: 25px; }
                    h4 { margin-top: 20px; }
                    table { border-collapse: collapse; margin: 15px 0; }
                    th, td { padding: 8px 12px; border: 1px solid #ddd; }
                    th { background-color: #f5f5f5; }
                </style>
                """;

        return ResponseEntity.ok(documentation);
    }
}
