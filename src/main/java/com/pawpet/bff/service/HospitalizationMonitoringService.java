package com.pawpet.bff.service;

import com.pawpet.bff.client.HospitalizationServiceClient;
import com.pawpet.bff.client.InventoryServiceClient;
import com.pawpet.bff.client.PatientServiceClient;
import com.pawpet.bff.dto.MonitoringSheetResponse;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/**
 * Service que orquesta la obtención de la hoja de monitoreo de internados
 * Combina datos de ms-control-and-tracer y enriquece con ms-invFarm
 */
@Service
public class HospitalizationMonitoringService {

    private final HospitalizationServiceClient hospitalizationServiceClient;
    private final InventoryServiceClient inventoryServiceClient;
    private final PatientServiceClient patientServiceClient;

    public HospitalizationMonitoringService(HospitalizationServiceClient hospitalizationServiceClient,
                                            InventoryServiceClient inventoryServiceClient,
                                            PatientServiceClient patientServiceClient) {
        this.hospitalizationServiceClient = hospitalizationServiceClient;
        this.inventoryServiceClient = inventoryServiceClient;
        this.patientServiceClient = patientServiceClient;
    }

    /**
     * Obtiene la hoja de monitoreo completa de una hospitalización
     * Orquesta: ms-control-and-tracer (hospitalización, medicamentos)
     */
    public Mono<MonitoringSheetResponse> getMonitoringSheet(UUID hospitalizationId) {
        // Obtener datos de hospitalización desde ms-control-and-tracer
        Mono<Map> hospitalizationMono = hospitalizationServiceClient.getHospitalizationById(hospitalizationId);
        
        // Obtener medicamentos
        Mono<List<Map>> medicationsMono = hospitalizationServiceClient
                .getMedicationsByHospitalizationId(hospitalizationId)
                .collectList();

        return Mono.zip(hospitalizationMono, medicationsMono)
                .map(tuple -> {
                    Map hospitalizationData = tuple.getT1();
                    List<Map> medications = tuple.getT2();

                    // Extraer información de la hospitalización
                    UUID id = UUID.fromString(hospitalizationData.get("id").toString());
                    Long patientId = ((Number) hospitalizationData.getOrDefault("patientId", 0L)).longValue();
                    String status = hospitalizationData.getOrDefault("status", "ACTIVE").toString();
                    java.time.LocalDateTime admittedAt = java.time.LocalDateTime.parse(hospitalizationData.get("admittedAt").toString());
                    String notes = (String) hospitalizationData.getOrDefault("notes", "");

                    return new MonitoringSheetResponse(
                            id,
                            patientId,
                            "", // patientName (podemos obtenerlo del patient service si queremos)
                            "", // veterinarianName
                            status,
                            admittedAt,
                            notes, // motivo
                            new ArrayList<>(), // vitalSigns (no hay endpoint en ms-control-and-tracer para esto)
                            new ArrayList<>(), // medications (podemos mapear los Map a DTO si queremos)
                            notes // observaciones
                    );
                });
    }

    /**
     * Obtiene todas las hospitalizaciones activas
     */
    public Flux<MonitoringSheetResponse> getActiveHospitalizations() {
        return hospitalizationServiceClient.getActiveHospitalizations()
                .flatMap(hospitalization -> {
                    UUID id = UUID.fromString(hospitalization.get("id").toString());
                    return getMonitoringSheet(id);
                });
    }

    /**
     * Agrega un nuevo medicamento a una hospitalización
     */
    public Mono<Map> addMedication(UUID hospitalizationId, Map medication) {
        return hospitalizationServiceClient.addMedication(hospitalizationId, medication);
    }

    /**
     * Crea una nueva hospitalización
     */
    public Mono<Map> createHospitalization(Long patientId, Map hospitalizationData) {
        // Mapear campos del frontend al formato del backend
        hospitalizationData.put("patientId", patientId);
        
        // Mapear 'reason' del frontend a 'notes' del backend
        if (hospitalizationData.containsKey("reason")) {
            hospitalizationData.put("notes", hospitalizationData.remove("reason"));
        }
        
        // Remover campo 'veterinarian' que no existe en el backend
        hospitalizationData.remove("veterinarian");
        
        return patientServiceClient.getPatientById(patientId)
                .defaultIfEmpty(Map.of()) // Si no hay paciente, usar un mapa vacío
                .flatMap(patient -> {
                    String ownerEmail = (String) patient.get("ownerEmail");
                    // Si no existe ownerEmail, usar el tutorId del frontend o un valor por defecto
                    String tutorId = ownerEmail != null ? ownerEmail : (String) hospitalizationData.getOrDefault("tutorId", "unknown");
                    hospitalizationData.put("tutorId", tutorId);
                    return hospitalizationServiceClient.createHospitalization(hospitalizationData);
                })
                .onErrorResume(error -> {
                    System.err.println("Error en createHospitalization: " + error.getMessage());
                    error.printStackTrace();
                    return Mono.empty();
                });
    }

    /**
     * Registra el alta de una hospitalización
     */
    public Mono<Map> dischargeHospitalization(UUID hospitalizationId) {
        return hospitalizationServiceClient.dischargeHospitalization(hospitalizationId);
    }

    /**
     * Obtiene los medicamentos de una hospitalización
     */
    public Mono<List<Map>> getMedicationsWithInventoryInfo(UUID hospitalizationId) {
        return hospitalizationServiceClient
                .getMedicationsByHospitalizationId(hospitalizationId)
                .collectList();
    }
}
