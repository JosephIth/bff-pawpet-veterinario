package com.pawpet.bff.dto;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

/**
 * DTO de respuesta para la hoja de monitoreo de internados
 */
public class MonitoringSheetResponse {
    private UUID id;
    private Long patientId;
    private String patientName;
    private String veterinarianName;
    private String status; // HOSPITALIZADO, EN_ALTA, etc.
    private LocalDateTime admissionDate;
    private String motivoHospitalizacion;
    private List<VitalSignsDTO> vitalSigns;
    private List<MedicationRecordDTO> medications;
    private String observacionesGenerales;

    public MonitoringSheetResponse() {
    }

    public MonitoringSheetResponse(UUID id, Long patientId, String patientName,
                                   String veterinarianName, String status, LocalDateTime admissionDate,
                                   String motivoHospitalizacion, List<VitalSignsDTO> vitalSigns,
                                   List<MedicationRecordDTO> medications, String observacionesGenerales) {
        this.id = id;
        this.patientId = patientId;
        this.patientName = patientName;
        this.veterinarianName = veterinarianName;
        this.status = status;
        this.admissionDate = admissionDate;
        this.motivoHospitalizacion = motivoHospitalizacion;
        this.vitalSigns = vitalSigns;
        this.medications = medications;
        this.observacionesGenerales = observacionesGenerales;
    }

    // Getters y Setters
    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public Long getHospitalizationId() {
        return patientId;
    }

    public void setHospitalizationId(Long hospitalizationId) {
        this.patientId = hospitalizationId;
    }

    public LocalDateTime getAdmittedAt() {
        return admissionDate;
    }

    public void setAdmittedAt(LocalDateTime admittedAt) {
        this.admissionDate = admittedAt;
    }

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

    public String getVeterinarianName() {
        return veterinarianName;
    }

    public void setVeterinarianName(String veterinarianName) {
        this.veterinarianName = veterinarianName;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public LocalDateTime getAdmissionDate() {
        return admissionDate;
    }

    public void setAdmissionDate(LocalDateTime admissionDate) {
        this.admissionDate = admissionDate;
    }

    public String getMotivoHospitalizacion() {
        return motivoHospitalizacion;
    }

    public void setMotivoHospitalizacion(String motivoHospitalizacion) {
        this.motivoHospitalizacion = motivoHospitalizacion;
    }

    public List<VitalSignsDTO> getVitalSigns() {
        return vitalSigns;
    }

    public void setVitalSigns(List<VitalSignsDTO> vitalSigns) {
        this.vitalSigns = vitalSigns;
    }

    public List<MedicationRecordDTO> getMedications() {
        return medications;
    }

    public void setMedications(List<MedicationRecordDTO> medications) {
        this.medications = medications;
    }

    public String getObservacionesGenerales() {
        return observacionesGenerales;
    }

    public void setObservacionesGenerales(String observacionesGenerales) {
        this.observacionesGenerales = observacionesGenerales;
    }
}
