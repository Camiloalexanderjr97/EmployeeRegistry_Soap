# Servicio SOAP para Gestión de Empleados

Este proyecto implementa un servicio web SOAP para la gestión de empleados, siguiendo los principios de la arquitectura limpia (Clean Architecture) y utilizando Spring Boot, JPA y MySQL.

## 🏗️ Arquitectura del Proyecto

El proyecto sigue una arquitectura limpia (Clean Architecture) organizada en las siguientes capas:

### 1. Dominio (Domain)
- Contiene las entidades del negocio y las interfaces de repositorio
- Define las reglas y comportamientos principales de la aplicación
- No tiene dependencias externas

### 2. Aplicación (Application)
- Implementa los casos de uso de la aplicación
- Contiene los DTOs y mappers
- Orquesta el flujo de datos entre la capa de dominio y la infraestructura

### 3. Infraestructura (Infrastructure)
- Implementaciones concretas de las interfaces definidas en el dominio
- Configuración de la base de datos
- Configuración del servicio web SOAP
- Mapeo de entidades a DTOs y viceversa

## 📋 Requisitos Previos

- Java 21 o superior
- Maven 3.6.3 o superior
- MySQL 8.0 o superior
- Un cliente SOAP (como Postman, SoapUI o similar)

## 🚀 Configuración Inicial

1. Clonar el repositorio
2. Configurar la base de datos MySQL:
   - Crear una base de datos llamada `soap_employees`
   - Configurar las credenciales en `application.properties`

3. Ejecutar la aplicación:
   ```bash
   mvn spring-boot:run
   ```

## 🌐 Servicios SOAP Disponibles

### 1. Crear Empleado
- **Endpoint**: `http://localhost:8080/ws`
- **Operación SOAP**: `createEmployeeRequest`
- **Descripción**: Permite registrar un nuevo empleado en el sistema

**Ejemplo de solicitud SOAP:**
```xml
<soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/"
                  xmlns:emp="http://example.com/soap/employees">
   <soapenv:Header/>
   <soapenv:Body>
      <emp:createEmployeeRequest>
         <emp:nombres>Juan</emp:nombres>
         <emp:apellidos>Perez</emp:apellidos>
         <emp:tipoDocumento>DNI</emp:tipoDocumento>
         <emp:numeroDocumento>12345678</emp:numeroDocumento>
         <emp:fechaNacimiento>1990-01-01</emp:fechaNacimiento>
         <emp:fechaVinculacionCompania>2023-01-15</emp:fechaVinculacionCompania>
         <emp:cargo>Desarrollador</emp:cargo>
         <emp:salario>3000.00</emp:salario>
      </emp:createEmployeeRequest>
   </soapenv:Body>
</soapenv:Envelope>
```

### 2. Obtener Empleado por ID
- **Endpoint**: `http://localhost:8080/ws`
- **Operación SOAP**: `getEmployeeRequest`
- **Descripción**: Obtiene los detalles de un empleado por su ID

**Ejemplo de solicitud SOAP:**
```xml
<soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/"
                  xmlns:emp="http://example.com/soap/employees">
   <soapenv:Header/>
   <soapenv:Body>
      <emp:getEmployeeRequest>
         <emp:id>1</emp:id>
      </emp:getEmployeeRequest>
   </soapenv:Body>
</soapenv:Envelope>
```

## 🔍 WSDL

El WSDL del servicio está disponible en:
```
http://localhost:8080/ws/employees.wsdl
```

## 🛠️ Tecnologías Utilizadas

- **Java 21** - Lenguaje de programación
- **Spring Boot** - Framework de aplicación
- **Spring Web Services** - Para servicios SOAP
- **Spring Data JPA** - Para acceso a datos
- **MySQL** - Base de datos relacional
- **Lombok** - Para reducir código boilerplate
- **MapStruct** - Para mapeo entre entidades y DTOs
- **Maven** - Gestión de dependencias

## 📊 Estructura de la Base de Datos

La aplicación crea automáticamente la siguiente tabla:

```sql
CREATE TABLE empleados (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nombres VARCHAR(100) NOT NULL,
    apellidos VARCHAR(100) NOT NULL,
    tipo_documento VARCHAR(20) NOT NULL,
    numero_documento VARCHAR(20) NOT NULL UNIQUE,
    fecha_nacimiento DATE NOT NULL,
    fecha_vinculacion_compania DATE NOT NULL,
    cargo VARCHAR(100) NOT NULL,
    salario DECIMAL(10,2) NOT NULL
);
```

## 🧪 Pruebas

Para ejecutar las pruebas unitarias:

```bash
mvn test
```

## 📄 Licencia

Este proyecto está bajo la Licencia MIT. Ver el archivo [LICENSE](LICENSE) para más detalles.

---

Desarrollado por [Tu Nombre] - 2025
