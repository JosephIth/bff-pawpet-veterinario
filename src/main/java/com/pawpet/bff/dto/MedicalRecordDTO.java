package com.pawpet.bff.dto;

import java.time.LocalDateTime;

/**
 * DTO para registros médicos provenientes de ms-patient
 */
public class MedicalRecordDTO {
    private Long id;
    private Long patientId;
    private String visitType;
    private String diagnosis;
    private String treatment;
    private String notes;
    private String medicamentoSku;
    private String vacunaSku;
    private LocalDateTime visitDate;
    private LocalDateTime createdAt;

    public MedicalRecordDTO() {
    }

    public MedicalRecordDTO(Long id, Long patientId, String visitType, String diagnosis, 
                           String treatment, String notes, String medicamentoSku, 
                           String vacunaSku, LocalDateTime visitDate, LocalDateTime createdAt) {
        this.id = id;
        this.patientId = patientId;
        this.visitType = visitType;
        this.diagnosis = diagnosis;
        this.treatment = treatment;
        this.notes = notes;
        this.medicamentoSku = medicamentoSku;
        this.vacunaSku = vacunaSku;
        this.visitDate = visitDate;
        this.createdAt = createdAt;
    }

    // Getters y Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getPatientId() {
        return patientId;
    }

    public void setPatientId(Long patientId) {
        this.patientId = patientId;
    }

    public String getVisitType() {
        return visitType;
    }

    public void setVisitType(String visitType) {
        this.visitType = visitType;
    }

    public String getDiagnosis() {
        return diagnosis;
    }

    public void setDiagnosis(String diagnosis) {
        this.diagnosis = diagnosis;
    }

    public String getTreatment() {
        return treatment;
    }

    public void setTreatment(String treatment) {
        this.treatment = treatment;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public String getMedicamentoSku() {
        return medicamentoSku;
    }

    public void setMedicamentoSku(String medicamentoSku) {
        this.medicamentoSku = medicamentoSku;
    }

    public String getVacunaSku() {
        return vacunaSku;
    }

    public void setVacunaSku(String vacunaSku) {
        this.vacunaSku = vacunaSku;
    }

    public LocalDateTime getVisitDate() {
        return visitDate;
    }

    public void setVisitDate(LocalDateTime visitDate) {
        this.visitDate = visitDate;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}