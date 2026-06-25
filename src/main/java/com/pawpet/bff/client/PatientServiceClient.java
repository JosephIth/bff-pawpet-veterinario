package com.pawpet.bff.client;

import com.pawpet.bff.config.WebClientConfig;
import com.pawpet.bff.dto.MedicalRecordDTO;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.List;
import java.util.Map;

/**
 * Client para comunicarse con ms-patient (Microservicio de Pacientes)
 * Puerto: 8082
 */
@Component
public class PatientServiceClient {

    private final WebClient webClient;

    public PatientServiceClient(WebClient.Builder webClientBuilder,
                                @Value("${microservices.patient.url}") String patientServiceUrl) {
        this.webClient = webClientBuilder
                .baseUrl(patientServiceUrl)
                .build();
    }

    /**
     * Obtiene todos los registros médicos de un paciente
     * GET /api/medical-records/patient/{patientId}
     */
    public Flux<MedicalRecordDTO> getMedicalRecordsByPatientId(Long patientId) {
        return webClient.get()
                .uri("/api/medical-records/patient/{patientId}", patientId)
                .retrieve()
                .bodyToFlux(MedicalRecordDTO.class)
                .onErrorResume(error -> {
                    System.err.println("Error al obtener registros médicos del paciente " + patientId + ": " + error.getMessage());
                    return Flux.empty();
                });
    }

    /**
     * Obtiene un registro médico por ID
     * GET /api/medical-records/{id}
     */
    public Mono<MedicalRecordDTO> getMedicalRecordById(Long id) {
        return webClient.get()
                .uri("/api/medical-records/{id}", id)
                .retrieve()
                .bodyToMono(MedicalRecordDTO.class)
                .onErrorResume(error -> {
                    System.err.println("Error al obtener registro médico " + id + ": " + error.getMessage());
                    return Mono.empty();
                });
    }

    /**
     * Obtiene todos los registros médicos
     * GET /api/medical-records
     */
    public Flux<MedicalRecordDTO> getAllMedicalRecords() {
        return webClient.get()
                .uri("/api/medical-records")
                .retrieve()
                .bodyToFlux(MedicalRecordDTO.class)
                .onErrorResume(error -> {
                    System.err.println("Error al obtener todos los registros médicos: " + error.getMessage());
                    return Flux.empty();
                });
    }

    /**
     * Obtiene todos los pacientes
     * GET /api/patients
     */
    public Flux<Map> getAllPatients() {
        return webClient.get()
                .uri("/api/patients")
                .retrieve()
                .bodyToFlux(Map.class)
                .onErrorResume(error -> {
                    System.err.println("Error al obtener todos los pacientes: " + error.getMessage());
                    return Flux.empty();
                });
    }

    /**
     * Obtiene pacientes filtrados por email del dueño
     * GET /api/patients?ownerEmail={email}
     */
    public Flux<Map> getPatientsByOwnerEmail(String ownerEmail) {
        return webClient.get()
                .uri(uriBuilder -> uriBuilder
                        .path("/api/patients")
                        .queryParam("ownerEmail", ownerEmail)
                        .build())
                .retrieve()
                .bodyToFlux(Map.class)
                .onErrorResume(error -> {
                    System.err.println("Error al obtener pacientes por email del dueño: " + error.getMessage());
                    return Flux.empty();
                });
    }

    /**
     * Obtiene un paciente por ID
     * GET /api/patients/{id}
     */
    public Mono<Map> getPatientById(Long id) {
        return webClient.get()
                .uri("/api/patients/{id}", id)
                .retrieve()
                .bodyToMono(Map.class)
                .onErrorResume(error -> {
                    System.err.println("Error al obtener paciente " + id + ": " + error.getMessage());
                    return Mono.empty();
                });
    }

    /**
     * Crea un nuevo paciente
     * POST /api/patients
     */
    public Mono<Map> createPatient(Map patientData) {
        return webClient.post()
                .uri("/api/patients")
                .bodyValue(patientData)
                .retrieve()
                .bodyToMono(Map.class)
                .onErrorResume(error -> {
                    System.err.println("Error al crear paciente: " + error.getMessage());
                    return Mono.empty();
                });
    }
}
