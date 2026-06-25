package com.pawpet.bff.service;

import com.pawpet.bff.client.InventoryServiceClient;
import com.pawpet.bff.client.PatientServiceClient;
import com.pawpet.bff.dto.MedicalRecordDTO;
import com.pawpet.bff.dto.MedicalHistoryResponse;
import com.pawpet.bff.dto.MedicationInfoDTO;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Service que orquesta la obtención del historial clínico tipificado
 * Combina datos de ms-patient y ms-invFarm
 */
@Service
public class MedicalHistoryService {

    private final PatientServiceClient patientServiceClient;
    private final InventoryServiceClient inventoryServiceClient;

    public MedicalHistoryService(PatientServiceClient patientServiceClient,
                                 InventoryServiceClient inventoryServiceClient) {
        this.patientServiceClient = patientServiceClient;
        this.inventoryServiceClient = inventoryServiceClient;
    }

    /**
     * Obtiene el historial clínico completo de un paciente
     * Orquesta: ms-patient (registros médicos) + ms-invFarm (información de medicamentos)
     */
    public Mono<MedicalHistoryResponse> getMedicalHistory(Long patientId) {
        // Obtener todos los registros médicos del paciente
        Flux<MedicalRecordDTO> recordsFlux = patientServiceClient.getMedicalRecordsByPatientId(patientId);
        
        return recordsFlux.collectList()
                .flatMap(records -> {
                    if (records.isEmpty()) {
                        return Mono.just(new MedicalHistoryResponse(patientId, "Paciente no encontrado", 
                                                                    new ArrayList<>(), new ArrayList<>()));
                    }

                    // Extraer todos los SKUs únicos de medicamentos y vacunas
                    Set<String> uniqueSkus = new HashSet<>();
                    for (MedicalRecordDTO record : records) {
                        if (record.getMedicamentoSku() != null && !record.getMedicamentoSku().isEmpty()) {
                            uniqueSkus.add(record.getMedicamentoSku());
                        }
                        if (record.getVacunaSku() != null && !record.getVacunaSku().isEmpty()) {
                            uniqueSkus.add(record.getVacunaSku());
                        }
                    }

                    // Obtener información de medicamentos desde ms-invFarm
                    if (uniqueSkus.isEmpty()) {
                        return Mono.just(new MedicalHistoryResponse(
                                patientId,
                                records.get(0).getPatientId().toString(),
                                records,
                                new ArrayList<>()
                        ));
                    }

                    // Consultar información de todos los medicamentos en batch
                    return inventoryServiceClient.getMedicationsBySkus(new ArrayList<>(uniqueSkus))
                            .collectList()
                            .map(medications -> new MedicalHistoryResponse(
                                    patientId,
                                    records.get(0).getPatientId().toString(),
                                    records,
                                    medications
                            ));
                });
    }

    /**
     * Obtiene el historial clínico tipificado por tipo de consulta
     */
    public Mono<MedicalHistoryResponse> getMedicalHistoryByType(Long patientId, String visitType) {
        return patientServiceClient.getMedicalRecordsByPatientId(patientId)
                .filter(record -> record.getVisitType() != null && 
                                 record.getVisitType().equalsIgnoreCase(visitType))
                .collectList()
                .flatMap(records -> {
                    if (records.isEmpty()) {
                        return Mono.just(new MedicalHistoryResponse(patientId, "Paciente no encontrado", 
                                                                    new ArrayList<>(), new ArrayList<>()));
                    }

                    Set<String> uniqueSkus = new HashSet<>();
                    for (MedicalRecordDTO record : records) {
                        if (record.getMedicamentoSku() != null && !record.getMedicamentoSku().isEmpty()) {
                            uniqueSkus.add(record.getMedicamentoSku());
                        }
                        if (record.getVacunaSku() != null && !record.getVacunaSku().isEmpty()) {
                            uniqueSkus.add(record.getVacunaSku());
                        }
                    }

                    if (uniqueSkus.isEmpty()) {
                        return Mono.just(new MedicalHistoryResponse(
                                patientId,
                                records.get(0).getPatientId().toString(),
                                records,
                                new ArrayList<>()
                        ));
                    }

                    return inventoryServiceClient.getMedicationsBySkus(new ArrayList<>(uniqueSkus))
                            .collectList()
                            .map(medications -> new MedicalHistoryResponse(
                                    patientId,
                                    records.get(0).getPatientId().toString(),
                                    records,
                                    medications
                            ));
                });
    }
}