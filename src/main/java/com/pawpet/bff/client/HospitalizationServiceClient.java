package com.pawpet.bff.client;

import com.pawpet.bff.dto.MedicationRecordDTO;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClientResponseException;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.Map;
import java.util.UUID;

/**
 * Client para comunicarse con ms-control-and-tracer (Microservicio de Agenda y Hospitalización)
 * Puerto: 8083
 */
@Component
public class HospitalizationServiceClient {

    private final WebClient webClient;

    public HospitalizationServiceClient(WebClient.Builder webClientBuilder,
                                        @Value("${microservices.hospitalization.url}") String hospitalizationServiceUrl) {
        this.webClient = webClientBuilder
                .baseUrl(hospitalizationServiceUrl)
                .build();
    }

    /**
     * Obtiene todas las hospitalizaciones activas
     * GET /hospitalization/active
     */
    public Flux<Map> getActiveHospitalizations() {
        return webClient.get()
                .uri("/hospitalization/active")
                .retrieve()
                .bodyToFlux(Map.class)
                .onErrorResume(error -> {
                    System.err.println("Error al obtener hospitalizaciones activas: " + error.getMessage());
                    if (error instanceof WebClientResponseException) {
                        WebClientResponseException ex = (WebClientResponseException) error;
                        System.err.println("Código de estado: " + ex.getStatusCode());
                        System.err.println("Cuerpo de respuesta: " + ex.getResponseBodyAsString());
                    }
                    error.printStackTrace();
                    return Flux.empty();
                });
    }

    /**
     * Obtiene una hospitalización por ID
     * GET /hospitalization/{id}
     */
    public Mono<Map> getHospitalizationById(UUID hospitalizationId) {
        return webClient.get()
                .uri("/hospitalization/{id}", hospitalizationId)
                .retrieve()
                .bodyToMono(Map.class)
                .onErrorResume(error -> {
                    System.err.println("Error al obtener hospitalización " + hospitalizationId + ": " + error.getMessage());
                    if (error instanceof WebClientResponseException) {
                        WebClientResponseException ex = (WebClientResponseException) error;
                        System.err.println("Código de estado: " + ex.getStatusCode());
                        System.err.println("Cuerpo de respuesta: " + ex.getResponseBodyAsString());
                    }
                    error.printStackTrace();
                    return Mono.empty();
                });
    }

    /**
     * Obtiene los registros de medicamentos de una hospitalización
     * GET /hospitalization/{id}/medication
     */
    public Flux<Map> getMedicationsByHospitalizationId(UUID hospitalizationId) {
        return webClient.get()
                .uri("/hospitalization/{id}/medication", hospitalizationId)
                .retrieve()
                .bodyToFlux(Map.class)
                .onErrorResume(error -> {
                    System.err.println("Error al obtener medicamentos de hospitalización " + hospitalizationId + ": " + error.getMessage());
                    if (error instanceof WebClientResponseException) {
                        WebClientResponseException ex = (WebClientResponseException) error;
                        System.err.println("Código de estado: " + ex.getStatusCode());
                        System.err.println("Cuerpo de respuesta: " + ex.getResponseBodyAsString());
                    }
                    error.printStackTrace();
                    return Flux.empty();
                });
    }

    /**
     * Registra una nueva aplicación de medicamento
     * POST /hospitalization/{id}/medication
     */
    public Mono<Map> addMedication(UUID hospitalizationId, Map medication) {
        return webClient.post()
                .uri("/hospitalization/{id}/medication", hospitalizationId)
                .bodyValue(medication)
                .retrieve()
                .bodyToMono(Map.class)
                .onErrorResume(error -> {
                    System.err.println("Error al agregar medicamento a hospitalización " + hospitalizationId + ": " + error.getMessage());
                    if (error instanceof WebClientResponseException) {
                        WebClientResponseException ex = (WebClientResponseException) error;
                        System.err.println("Código de estado: " + ex.getStatusCode());
                        System.err.println("Cuerpo de respuesta: " + ex.getResponseBodyAsString());
                    }
                    error.printStackTrace();
                    return Mono.empty();
                });
    }

    /**
     * Crea una nueva hospitalización
     * POST /hospitalization
     */
    public Mono<Map> createHospitalization(Map hospitalizationData) {
        System.out.println("Enviando solicitud para crear hospitalización con datos: " + hospitalizationData);
        return webClient.post()
                .uri("/hospitalization")
                .bodyValue(hospitalizationData)
                .retrieve()
                .bodyToMono(Map.class)
                .onErrorResume(error -> {
                    System.err.println("Error al crear hospitalización: " + error.getMessage());
                    if (error instanceof WebClientResponseException) {
                        WebClientResponseException ex = (WebClientResponseException) error;
                        System.err.println("Código de estado: " + ex.getStatusCode());
                        System.err.println("Cuerpo de respuesta: " + ex.getResponseBodyAsString());
                    }
                    error.printStackTrace();
                    return Mono.empty();
                });
    }

    /**
     * Registra el alta de una hospitalización
     * PATCH /hospitalization/{id}/discharge
     */
    public Mono<Map> dischargeHospitalization(UUID hospitalizationId) {
        return webClient.patch()
                .uri("/hospitalization/{id}/discharge", hospitalizationId)
                .retrieve()
                .bodyToMono(Map.class)
                .onErrorResume(error -> {
                    System.err.println("Error al dar de alta hospitalización " + hospitalizationId + ": " + error.getMessage());
                    if (error instanceof WebClientResponseException) {
                        WebClientResponseException ex = (WebClientResponseException) error;
                        System.err.println("Código de estado: " + ex.getStatusCode());
                        System.err.println("Cuerpo de respuesta: " + ex.getResponseBodyAsString());
                    }
                    error.printStackTrace();
                    return Mono.empty();
                });
    }
}
