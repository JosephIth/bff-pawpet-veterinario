package com.pawpet.bff.controller;

import com.pawpet.bff.dto.MedicalHistoryResponse;
import com.pawpet.bff.service.MedicalHistoryService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

/**
 * Controller para endpoints de historial clínico tipificado
 * Portal Médico - Acceso al historial clínico
 */
@RestController
@RequestMapping("/patients")
@Tag(name = "Historial Clínico", description = "API para consulta de historiales clínicos tipificados")
public class MedicalHistoryController {

    private final MedicalHistoryService medicalHistoryService;

    public MedicalHistoryController(MedicalHistoryService medicalHistoryService) {
        this.medicalHistoryService = medicalHistoryService;
    }

    @GetMapping("/{patientId}/medical-history")
    @Operation(
        summary = "Obtener historial clínico completo de un paciente",
        description = "Retorna el historial clínico tipificado con información enriquecida de medicamentos desde el inventario"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Historial clínico obtenido exitosamente"),
        @ApiResponse(responseCode = "404", description = "Paciente no encontrado"),
        @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    })
    public Mono<ResponseEntity<MedicalHistoryResponse>> getMedicalHistory(
            @Parameter(description = "ID del paciente", example = "1") @PathVariable Long patientId) {
        
        return medicalHistoryService.getMedicalHistory(patientId)
                .map(ResponseEntity::ok)
                .onErrorResume(error -> {
                    System.err.println("Error en MedicalHistoryController: " + error.getMessage());
                    return Mono.just(ResponseEntity.internalServerError().build());
                });
    }
}