# BFF PawPet Veterinario

Backend For Frontend (BFF) para el Portal Médico de la plataforma PawPet.

## Descripción

Este microservicio actúa como capa intermedia entre el frontend React del Portal Médico y los microservicios backend, orquestando las llamadas y enriqueciendo las respuestas para optimizar la experiencia del usuario médico.

## Funcionalidades

### 1. Historial Clínico Tipificado
- **Endpoint**: `GET /bff/vet/patients/{patientId}/medical-history`
- **Descripción**: Obtiene el historial clínico completo de un paciente con información enriquecida de medicamentos
- **Orquestación**: 
  - Consulta a `ms-patient` (puerto 8082) para obtener registros médicos
  - Consulta a `ms-invFarm` (puerto 8080) para obtener detalles de medicamentos por SKU
  - Combina y transforma la información en una respuesta tipificada

### 2. Hoja de Monitoreo Interactiva para Internados
- **Endpoint**: `GET /bff/vet/hospitalization/active`
  - Obtiene todas las hospitalizaciones activas con su monitoreo completo
  
- **Endpoint**: `GET /bff/vet/hospitalization/{id}/monitoring`
  - Obtiene la hoja de monitoreo detallada de una hospitalización específica
  
- **Endpoint**: `POST /bff/vet/hospitalization/{id}/medications`
  - Registra una nueva aplicación de medicamento
  
- **Endpoint**: `GET /bff/vet/hospitalization/{id}/medications`
  - Obtiene el historial de medicamentos aplicados

- **WebSocket**: `ws://localhost:8084/ws/hospitalization`
  - Actualizaciones en tiempo real de constantes vitales
  - Notificaciones de nuevos medicamentos
  - Cambios de estado de hospitalización

## Arquitectura

```
┌─────────────┐
│   React     │
│  (Frontend) │
└──────┬──────┘
       │
       ▼
┌─────────────────────────────────────┐
│   BFF PawPet Veterinario (8084)     │
│  ┌────────────────────────────────┐ │
│  │  Controllers                  │ │
│  │  - MedicalHistoryController   │ │
│  │  - HospitalizationController  │ │
│  └──────────────┬─────────────────┘ │
│                 │                   │
│  ┌──────────────▼─────────────────┐ │
│  │  Services (Orquestación)      │ │
│  │  - MedicalHistoryService      │ │
│  │  - HospitalizationMonitoring  │ │
│  └──────────────┬─────────────────┘ │
│                 │                   │
│  ┌──────────────▼─────────────────┐ │
│  │  Clients (WebClient)          │ │
│  │  - PatientServiceClient       │ │
│  │  - HospitalizationClient      │ │
│  │  - InventoryServiceClient     │ │
│  └───────────────────────────────┘ │
└─────────────────────────────────────┘
       │           │           │
       ▼           ▼           ▼
   ┌──────┐   ┌──────────┐  ┌──────────┐
   │ms-   │   │ms-ctrl-  │  │ms-invFarm│
   │patient│   │and-tracer│  │  (8080)  │
   │(8082)│   │  (8083)  │  └──────────┘
   └──────┘   └──────────┘
```

## Tecnologías Utilizadas

- **Spring Boot 3.2.0**: Framework base
- **Spring WebFlux**: Programación reactiva con WebClient
- **Spring Security**: Seguridad básica
- **Spring WebSocket**: Comunicación en tiempo real
- **Resilience4j**: Circuit Breaker para tolerancia a fallos
- **SpringDoc OpenAPI**: Documentación automática de API
- **Project Reactor**: Programación reactiva

## Configuración

### Puertos
- **BFF**: 8084
- **ms-auth**: 3001
- **ms-patient**: 8082
- **ms-control-and-tracer**: 8083
- **ms-invFarm**: 8080

### Variables de Entorno

Las URLs de los microservicios se configuran en `application.yml`:

```yaml
microservices:
  auth:
    url: http://localhost:3001
  patient:
    url: http://localhost:8082
  hospitalization:
    url: http://localhost:8083
  inventory:
    url: http://localhost:8080
```

## Ejecución

### Requisitos
- Java 17+
- Maven 3.8+

### Comandos

```bash
# Compilar el proyecto
mvn clean compile

# Ejecutar la aplicación
mvn spring-boot:run

# O compilar y ejecutar el JAR
mvn clean package
java -jar target/bff-pawpet-veterinario-1.0.0.jar
```

## Endpoints Principales

### Historial Clínico
```
GET /bff/vet/patients/{patientId}/medical-history
```

**Respuesta**:
```json
{
  "patientId": 1,
  "patientName": "Firulais",
  "records": [...],
  "medications": [...],
  "generatedAt": "2024-01-15T10:30:00"
}
```

### Hospitalizaciones Activas
```
GET /bff/vet/hospitalization/active
```

### Monitoreo de Hospitalización
```
GET /bff/vet/hospitalization/{id}/monitoring
```

### Registrar Medicamento
```
POST /bff/vet/hospitalization/{id}/medications
Content-Type: application/json

{
  "medicamentoSku": "MED-001",
  "dosis": 2.5,
  "unidadMedida": "mg",
  "viaAdministracion": "INTRAVENOSA",
  "fechaAplicacion": "2024-01-15T10:00:00",
  "aplicadoPor": "Dr. Rodríguez"
}
```

### Obtener Medicamentos
```
GET /bff/vet/hospitalization/{id}/medications
```

## WebSocket

### Conexión
```javascript
const stompClient = over('ws://localhost:8084/ws/hospitalization');
stompClient.connect({}, function(frame) {
    console.log('Conectado: ' + frame);
    
    // Suscribirse a actualizaciones de constantes vitales
    stompClient.subscribe('/topic/hospitalization/1/vital-signs', function(message) {
        const vitalSigns = JSON.parse(message.body);
        console.log('Constantes vitales actualizadas:', vitalSigns);
    });
    
    // Suscribirse a actualizaciones de medicamentos
    stompClient.subscribe('/topic/hospitalization/1/medications', function(message) {
        const medication = JSON.parse(message.body);
        console.log('Nuevo medicamento:', medication);
    });
    
    // Suscribirse a cambios de estado
    stompClient.subscribe('/topic/hospitalization/1/status', function(message) {
        const status = JSON.parse(message.body);
        console.log('Estado actualizado:', status);
    });
});
```

## Documentación API

Una vez iniciada la aplicación, la documentación OpenAPI está disponible en:
- **Swagger UI**: http://localhost:8084/swagger-ui.html
- **OpenAPI JSON**: http://localhost:8084/v3/api-docs

## Manejo de Errores

El BFF implementa las siguientes estrategias de tolerancia a fallos:

1. **Circuit Breaker**: Se activa después de 5 llamadas fallidas con 50% de tasa de fallo
2. **Timeouts**: 
   - Conexión: 2 segundos
   - Lectura: 3 segundos
   - Escritura: 2 segundos
3. **Fallbacks**: Retorna valores vacíos en caso de error en microservicios

## Estructura del Proyecto

```
bff-pawpet-veterinario/
├── src/main/java/com/pawpet/bff/
│   ├── BffPawpetVeterinarioApplication.java
│   ├── config/
│   │   ├── WebClientConfig.java
│   │   ├── SecurityConfig.java
│   │   └── WebSocketConfig.java
│   ├── controller/
│   │   ├── MedicalHistoryController.java
│   │   └── HospitalizationController.java
│   ├── service/
│   │   ├── MedicalHistoryService.java
│   │   └── HospitalizationMonitoringService.java
│   ├── client/
│   │   ├── PatientServiceClient.java
│   │   ├── HospitalizationServiceClient.java
│   │   └── InventoryServiceClient.java
│   ├── dto/
│   │   ├── MedicalHistoryResponse.java
│   │   ├── MedicalRecordDTO.java
│   │   ├── MedicationInfoDTO.java
│   │   ├── MonitoringSheetResponse.java
│   │   ├── VitalSignsDTO.java
│   │   └── MedicationRecordDTO.java
│   └── websocket/
│       ├── HospitalizationWebSocketController.java
│       └── HospitalizationWebSocketHandler.java
└── src/main/resources/
    └── application.yml
```

## Próximos Pasos

- [ ] Implementar propagación de JWT a microservicios
- [ ] Agregar autenticación y autorización por roles
- [ ] Implementar cache de medicamentos frecuentes
- [ ] Agregar métricas y monitoreo con Micrometer
- [ ] Implementar tests unitarios y de integración
- [ ] Configurar Resilience4j con anotaciones @CircuitBreaker

## Autor

Desarrollado para PawPet Startup - DuocUC 2026# bff-pawpet-veterinario
