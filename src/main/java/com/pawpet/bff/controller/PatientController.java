package com.pawpet.bff.controller;

import com.pawpet.bff.client.PatientServiceClient;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.Map;

@RestController
@RequestMapping("/patients")
@Tag(name = "Pacientes BFF", description = "API para gestión de pacientes desde el portal veterinario")
public class PatientController {

    private final PatientServiceClient patientServiceClient;

    public PatientController(PatientServiceClient patientServiceClient) {
        this.patientServiceClient = patientServiceClient;
    }

    @GetMapping
    @Operation(summary = "Obtener todos los pacientes", description = "Retorna la lista completa de pacientes")
    public Flux<Map> getAllPatients(
            @RequestParam(required = false) String ownerEmail) {
        if (ownerEmail != null && !ownerEmail.isEmpty()) {
            return patientServiceClient.getPatientsByOwnerEmail(ownerEmail);
        }
        return patientServiceClient.getAllPatients();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtener paciente por ID", description = "Retorna un paciente específico")
    public Mono<ResponseEntity<Map>> getPatientById(@PathVariable Long id) {
        return patientServiceClient.getPatientById(id)
                .map(ResponseEntity::ok)
                .switchIfEmpty(Mono.just(ResponseEntity.notFound().build()));
    }

    @PostMapping
    @Operation(summary = "Crear paciente", description = "Crea un nuevo paciente/mascota")
    public Mono<ResponseEntity<Map>> createPatient(@RequestBody Map patientData) {
        return patientServiceClient.createPatient(patientData)
                .map(ResponseEntity::ok)
                .switchIfEmpty(Mono.just(ResponseEntity.badRequest().build()));
    }
}
