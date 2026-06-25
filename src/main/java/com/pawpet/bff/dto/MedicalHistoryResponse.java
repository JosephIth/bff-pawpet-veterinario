package com.pawpet.bff.dto;

import java.time.LocalDateTime;
import java.util.List;

/**
 * DTO de respuesta para el historial clínico tipificado
 * Enriquecido con información de medicamentos desde ms-invFarm
 */
public class MedicalHistoryResponse {
    private Long patientId;
    private String patientName;
    private List<MedicalRecordDTO> records;
    private List<MedicationInfoDTO> medications;
    private LocalDateTime generatedAt;

    public MedicalHistoryResponse() {
        this.generatedAt = LocalDateTime.now();
    }

    public MedicalHistoryResponse(Long patientId, String patientName, List<MedicalRecordDTO> records, List<MedicationInfoDTO> medications) {
        this.patientId = patientId;
        this.patientName = patientName;
        this.records = records;
        this.medications = medications;
        this.generatedAt = LocalDateTime.now();
    }

    // Getters y Setters
    public Long getPatientId() {
        return patientId;
    }

    public void setPatientId(Long patientId) {
        this.patientId = patientId;
    }

    public String getPatientName() {
        return patientName;
    }

    public void setPatientName(String patientName) {
        this.patientName = patientName;
    }

    public List<MedicalRecordDTO> getRecords() {
        return records;
    }

    public void setRecords(List<MedicalRecordDTO> records) {
        this.records = records;
    }

    public List<MedicationInfoDTO> getMedications() {
        return medications;
    }

    public void setMedications(List<MedicationInfoDTO> medications) {
        this.medications = medications;
    }

    public LocalDateTime getGeneratedAt() {
        return generatedAt;
    }

    public void setGeneratedAt(LocalDateTime generatedAt) {
        this.generatedAt = generatedAt;
    }
}