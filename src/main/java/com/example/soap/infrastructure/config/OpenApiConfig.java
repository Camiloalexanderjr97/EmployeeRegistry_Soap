package com.example.soap.infrastructure.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.Operation;
import io.swagger.v3.oas.models.PathItem;
import io.swagger.v3.oas.models.Paths;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.media.Content;
import io.swagger.v3.oas.models.media.MediaType;
import io.swagger.v3.oas.models.media.Schema;
import io.swagger.v3.oas.models.parameters.RequestBody;
import io.swagger.v3.oas.models.responses.ApiResponse;
import io.swagger.v3.oas.models.responses.ApiResponses;
import io.swagger.v3.oas.models.servers.Server;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;
import java.util.Map;

@Configuration
public class OpenApiConfig {

    @Value("${server.port:8080}")
    private String serverPort;

    private static final String SOAP_NAMESPACE = "http://example.com/soap/employees";
    private static final String TEXT_XML = org.springframework.http.MediaType.TEXT_XML_VALUE;
    
    // Enable Swagger UI for SOAP endpoints
    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
            .info(new Info()
                .title("SOAP Web Service API")
                .version("1.0")
                .description("Documentation for SOAP Web Services"))
            .addServersItem(new Server().url("/"));
    }

    @Bean
    public OpenAPI soapOpenAPI() {
        // Example SOAP request for createEmployee
        String createEmployeeExample = """
        <soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/"
                         xmlns:emp="http://example.com/soap/employees">
           <soapenv:Header/>
           <soapenv:Body>
              <emp:createEmployeeRequest>
                 <nombres>Juan</nombres>
                 <apellidos>Perez</apellidos>
                 <tipoDocumento>DNI</tipoDocumento>
                 <numeroDocumento>12345678</numeroDocumento>
                 <fechaNacimiento>1990-01-01</fechaNacimiento>
                 <fechaVinculacionCompania>2023-01-15</fechaVinculacionCompania>
                 <cargo>Desarrollador</cargo>
                 <salario>3000.00</salario>
              </emp:createEmployeeRequest>
           </soapenv:Body>
        </soapenv:Envelope>
        """;

        // Example SOAP request for getEmployee
        String getEmployeeExample = """
        <soapenv:Envelope xmlns:soapenv="http://schemas.xmlsopt.org/soap/envelope/"
                         xmlns:emp="http://example.com/soap/employees">
           <soapenv:Header/>
           <soapenv:Body>
              <emp:getEmployeeRequest>
                 <id>1</id>
              </emp:getEmployeeRequest>
           </soapenv:Body>
        </soapenv:Envelope>
        """;

        // Example SOAP response
        String responseExample = """
        <SOAP-ENV:Envelope xmlns:SOAP-ENV="http://schemas.xmlsoap.org/soap/envelope/">
           <SOAP-ENV:Header/>
           <SOAP-ENV:Body>
              <ns2:createEmployeeResponse xmlns:ns2="http://example.com/soap/employees">
                 <id>1</id>
                 <nombres>Juan</nombres>
                 <apellidos>Perez</apellidos>
                 <tipoDocumento>DNI</tipoDocumento>
                 <numeroDocumento>12345678</numeroDocumento>
                 <fechaNacimiento>1990-01-01</fechaNacimiento>
                 <fechaVinculacionCompania>2023-01-15</fechaVinculacionCompania>
                 <cargo>Desarrollador</cargo>
                 <salario>3000.00</salario>
                 <mensaje>Empleado creado exitosamente</mensaje>
              </ns2:createEmployeeResponse>
           </SOAP-ENV:Body>
        </SOAP-ENV:Envelope>
        """;

        // Create media type for request
        MediaType requestMediaType = new MediaType()
            .schema(new Schema<>()
                .type("string")
                .example(createEmployeeExample + "\n\n" + getEmployeeExample));

        // Create media type for response
        MediaType responseMediaType = new MediaType()
            .schema(new Schema<>()
                .type("string")
                .example(responseExample));

        // Create OpenAPI configuration
        return new OpenAPI()
            .info(new Info()
                .title("SOAP Web Service API")
                .version("1.0")
                .description("Documentación de los servicios SOAP expuestos en /ws")
                .contact(new Contact()
                    .name("Soporte")
                    .email("soporte@empresa.com"))
                .license(new License()
                    .name("Apache 2.0")
                    .url("https://www.apache.org/licenses/LICENSE-2.0.html")))
            .servers(List.of(
                new Server()
                    .url(String.format("http://localhost:%s", serverPort))
                    .description("Servidor de desarrollo")))
            .paths(new Paths()
                .addPathItem("/ws", new PathItem()
                    .description("Endpoint principal para servicios SOAP")
                    .post(new Operation()
                        .summary("Servicio SOAP de Empleados")
                        .description("Endpoint para operaciones SOAP relacionadas con empleados")
                        .tags(List.of("SOAP"))
                        .requestBody(new RequestBody()
                            .description("Mensaje SOAP")
                            .content(new Content()
                                .addMediaType(TEXT_XML, requestMediaType))
                            .required(true))
                        .responses(new ApiResponses()
                            .addApiResponse("200", new ApiResponse()
                                .description("Respuesta SOAP exitosa")
                                .content(new Content()
                                    .addMediaType(TEXT_XML, responseMediaType)))))));
    }

}
