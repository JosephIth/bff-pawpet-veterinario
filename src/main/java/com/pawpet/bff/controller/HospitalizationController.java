package com.pawpet.bff.controller;

import com.pawpet.bff.dto.MonitoringSheetResponse;
import com.pawpet.bff.service.HospitalizationMonitoringService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.Map;
import java.util.UUID;

/**
 * Controller para endpoints de hospitalización y monitoreo
 * Portal Médico - Hoja de monitoreo interactiva para internados
 */
@RestController
@RequestMapping("/hospitalization")
@Tag(name = "Hospitalización y Monitoreo", description = "API para gestión de hospitalizaciones y monitoreo de pacientes")
public class HospitalizationController {

    private final HospitalizationMonitoringService hospitalizationMonitoringService;

    public HospitalizationController(HospitalizationMonitoringService hospitalizationMonitoringService) {
        this.hospitalizationMonitoringService = hospitalizationMonitoringService;
    }

    @GetMapping("/active")
    @Operation(
        summary = "Obtener todas las hospitalizaciones activas",
        description = "Retorna lista de hospitalizaciones activas con su hoja de monitoreo completa"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Hospitalizaciones activas obtenidas exitosamente"),
        @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    })
    public Flux<MonitoringSheetResponse> getActiveHospitalizations() {
        return hospitalizationMonitoringService.getActiveHospitalizations();
    }

    @GetMapping("/{id}/monitoring")
    @Operation(
        summary = "Obtener hoja de monitoreo de una hospitalización",
        description = "Retorna la hoja de monitoreo completa con constantes vitales y medicamentos"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Hoja de monitoreo obtenida exitosamente"),
        @ApiResponse(responseCode = "404", description = "Hospitalización no encontrada"),
        @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    })
    public Mono<ResponseEntity<MonitoringSheetResponse>> getMonitoringSheet(
            @Parameter(description = "ID de la hospitalización") @PathVariable UUID id) {
        
        return hospitalizationMonitoringService.getMonitoringSheet(id)
                .map(ResponseEntity::ok)
                .onErrorResume(error -> {
                    System.err.println("Error en HospitalizationController: " + error.getMessage());
                    return Mono.just(ResponseEntity.internalServerError().build());
                });
    }

    @PostMapping("/{id}/medications")
    @Operation(
        summary = "Registrar aplicación de medicamento",
        description = "Registra una nueva aplicación de medicamento en una hospitalización"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Medicamento registrado exitosamente"),
        @ApiResponse(responseCode = "404", description = "Hospitalización no encontrada"),
        @ApiResponse(responseCode = "400", description = "Datos de entrada inválidos"),
        @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    })
    public Mono<ResponseEntity<Map>> addMedication(
            @Parameter(description = "ID de la hospitalización") @PathVariable UUID id,
            @RequestBody Map medication) {
        
        return hospitalizationMonitoringService.addMedication(id, medication)
                .map(ResponseEntity::ok)
                .onErrorResume(error -> {
                    System.err.println("Error al agregar medicamento: " + error.getMessage());
                    return Mono.just(ResponseEntity.internalServerError().build());
                });
    }

    @GetMapping("/{id}/medications")
    @Operation(
        summary = "Obtener medicamentos de una hospitalización",
        description = "Retorna la lista de medicamentos aplicados en una hospitalización"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Medicamentos obtenidos exitosamente"),
        @ApiResponse(responseCode = "404", description = "Hospitalización no encontrada"),
        @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    })
    public Flux<Map> getMedications(
            @Parameter(description = "ID de la hospitalización") @PathVariable UUID id) {
        
        return hospitalizationMonitoringService.getMedicationsWithInventoryInfo(id)
                .flatMapIterable(medications -> medications);
    }

    @PostMapping
    @Operation(summary = "Crear hospitalización", description = "Crea un nuevo ingreso de hospitalización")
    public Mono<ResponseEntity<Map>> createHospitalization(@RequestBody Map hospitalizationData) {
        Object patientIdObj = hospitalizationData.get("patientId");
        
        if (patientIdObj == null) {
            return Mono.just(ResponseEntity.badRequest().build());
        }

        Long patientId = (patientIdObj instanceof Number) 
            ? ((Number) patientIdObj).longValue() 
            : Long.parseLong(patientIdObj.toString());
        
        return hospitalizationMonitoringService.createHospitalization(patientId, hospitalizationData)
                .map(ResponseEntity::ok)
                .switchIfEmpty(Mono.just(ResponseEntity.badRequest().build()));
    }

    @PatchMapping("/{id}/discharge")
    @Operation(summary = "Dar de alta paciente", description = "Registra el alta médica de un paciente hospitalizado")
    public Mono<ResponseEntity<Map>> dischargeHospitalization(@PathVariable UUID id) {
        return hospitalizationMonitoringService.dischargeHospitalization(id)
                .map(ResponseEntity::ok)
                .switchIfEmpty(Mono.just(ResponseEntity.notFound().build()));
    }
}
