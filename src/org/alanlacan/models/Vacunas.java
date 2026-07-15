package org.alanlacan.models;

public class Vacunas {
    private int codigoVacuna;
    private String nombreVacuna;
    private String descripcion;
    private String dosis;
    private int frecuenciaMes;

    public Vacunas() {
    }

    public Vacunas(int codigoVacuna, String nombreVacuna, String descripcion, String dosis, int frecuenciaMes) {
        this.codigoVacuna = codigoVacuna;
        this.nombreVacuna = nombreVacuna;
        this.descripcion = descripcion;
        this.dosis = dosis;
        this.frecuenciaMes = frecuenciaMes;
    }

    public int getCodigoVacuna() {
        return codigoVacuna;
    }

    public void setCodigoVacuna(int codigoVacuna) {
        this.codigoVacuna = codigoVacuna;
    }

    public String getNombreVacuna() {
        return nombreVacuna;
    }

    public void setNombreVacuna(String nombreVacuna) {
        this.nombreVacuna = nombreVacuna;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getDosis() {
        return dosis;
    }

    public void setDosis(String dosis) {
        this.dosis = dosis;
    }

    public int getFrecuenciaMes() {
        return frecuenciaMes;
    }

    public void setFrecuenciaMes(int frecuenciaMes) {
        this.frecuenciaMes = frecuenciaMes;
    }

    
    
    
}
