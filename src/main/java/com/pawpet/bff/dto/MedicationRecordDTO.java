package com.pawpet.bff.dto;

import java.time.LocalDateTime;

/**
 * DTO para registros de aplicación de medicamentos en hospitalización
 */
public class MedicationRecordDTO {
    private Long id;
    private Long hospitalizationId;
    private String medicamentoSku;
    private String nombreMedicamento;
    private Double dosis;
    private String unidadMedida;
    private String viaAdministracion;
    private LocalDateTime fechaAplicacion;
    private String aplicadoPor;
    private String observaciones;
    private Boolean descuentoInventarioAplicado;

    public MedicationRecordDTO() {
    }

    public MedicationRecordDTO(Long id, Long hospitalizationId, String medicamentoSku, 
                              String nombreMedicamento, Double dosis, String unidadMedida, 
                              String viaAdministracion, LocalDateTime fechaAplicacion, 
                              String aplicadoPor, String observaciones, 
                              Boolean descuentoInventarioAplicado) {
        this.id = id;
        this.hospitalizationId = hospitalizationId;
        this.medicamentoSku = medicamentoSku;
        this.nombreMedicamento = nombreMedicamento;
        this.dosis = dosis;
        this.unidadMedida = unidadMedida;
        this.viaAdministracion = viaAdministracion;
        this.fechaAplicacion = fechaAplicacion;
        this.aplicadoPor = aplicadoPor;
        this.observaciones = observaciones;
        this.descuentoInventarioAplicado = descuentoInventarioAplicado;
    }

    // Getters y Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getHospitalizationId() {
        return hospitalizationId;
    }

    public void setHospitalizationId(Long hospitalizationId) {
        this.hospitalizationId = hospitalizationId;
    }

    public String getMedicamentoSku() {
        return medicamentoSku;
    }

    public void setMedicamentoSku(String medicamentoSku) {
        this.medicamentoSku = medicamentoSku;
    }

    public String getNombreMedicamento() {
        return nombreMedicamento;
    }

    public void setNombreMedicamento(String nombreMedicamento) {
        this.nombreMedicamento = nombreMedicamento;
    }

    public Double getDosis() {
        return dosis;
    }

    public void setDosis(Double dosis) {
        this.dosis = dosis;
    }

    public String getUnidadMedida() {
        return unidadMedida;
    }

    public void setUnidadMedida(String unidadMedida) {
        this.unidadMedida = unidadMedida;
    }

    public String getViaAdministracion() {
        return viaAdministracion;
    }

    public void setViaAdministracion(String viaAdministracion) {
        this.viaAdministracion = viaAdministracion;
    }

    public LocalDateTime getFechaAplicacion() {
        return fechaAplicacion;
    }

    public void setFechaAplicacion(LocalDateTime fechaAplicacion) {
        this.fechaAplicacion = fechaAplicacion;
    }

    public String getAplicadoPor() {
        return aplicadoPor;
    }

    public void setAplicadoPor(String aplicadoPor) {
        this.aplicadoPor = aplicadoPor;
    }

    public String getObservaciones() {
        return observaciones;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }

    public Boolean getDescuentoInventarioAplicado() {
        return descuentoInventarioAplicado;
    }

    public void setDescuentoInventarioAplicado(Boolean descuentoInventarioAplicado) {
        this.descuentoInventarioAplicado = descuentoInventarioAplicado;
    }
}