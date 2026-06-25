package com.pawpet.bff.dto;

/**
 * DTO para información de medicamentos enriquecida desde ms-invFarm
 */
public class MedicationInfoDTO {
    private String sku;
    private String nombre;
    private String descripcion;
    private String tipo; // MEDICAMENTO, VACUNA, INSUMO
    private String laboratorio;
    private String presentacion;
    private Integer stockActual;
    private String loteActivo;
    private String fechaVencimiento;

    public MedicationInfoDTO() {
    }

    public MedicationInfoDTO(String sku, String nombre, String descripcion, String tipo, 
                            String laboratorio, String presentacion, Integer stockActual, 
                            String loteActivo, String fechaVencimiento) {
        this.sku = sku;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.tipo = tipo;
        this.laboratorio = laboratorio;
        this.presentacion = presentacion;
        this.stockActual = stockActual;
        this.loteActivo = loteActivo;
        this.fechaVencimiento = fechaVencimiento;
    }

    // Getters y Setters
    public String getSku() {
        return sku;
    }

    public void setSku(String sku) {
        this.sku = sku;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getLaboratorio() {
        return laboratorio;
    }

    public void setLaboratorio(String laboratorio) {
        this.laboratorio = laboratorio;
    }

    public String getPresentacion() {
        return presentacion;
    }

    public void setPresentacion(String presentacion) {
        this.presentacion = presentacion;
    }

    public Integer getStockActual() {
        return stockActual;
    }

    public void setStockActual(Integer stockActual) {
        this.stockActual = stockActual;
    }

    public String getLoteActivo() {
        return loteActivo;
    }

    public void setLoteActivo(String loteActivo) {
        this.loteActivo = loteActivo;
    }

    public String getFechaVencimiento() {
        return fechaVencimiento;
    }

    public void setFechaVencimiento(String fechaVencimiento) {
        this.fechaVencimiento = fechaVencimiento;
    }
}