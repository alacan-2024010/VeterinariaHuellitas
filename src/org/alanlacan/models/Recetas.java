
package org.alanlacan.models;

public class Recetas {
    private int codigoReceta;
    private String dosis;
    private String frecuencia;
    private int duracionDia;
    private String indicaciones;
    private int codigoConsulta;
    private int codigoMedicamento;

    public Recetas() {
    }

    public Recetas(int codigoReceta, String dosis, String frecuencia, int duracionDia, String indicaciones, int codigoConsulta, int codigoMedicamento) {
        this.codigoReceta = codigoReceta;
        this.dosis = dosis;
        this.frecuencia = frecuencia;
        this.duracionDia = duracionDia;
        this.indicaciones = indicaciones;
        this.codigoConsulta = codigoConsulta;
        this.codigoMedicamento = codigoMedicamento;
    }

    public int getCodigoReceta() {
        return codigoReceta;
    }

    public void setCodigoReceta(int codigoReceta) {
        this.codigoReceta = codigoReceta;
    }

    public String getDosis() {
        return dosis;
    }

    public void setDosis(String dosis) {
        this.dosis = dosis;
    }

    public String getFrecuencia() {
        return frecuencia;
    }

    public void setFrecuencia(String frecuencia) {
        this.frecuencia = frecuencia;
    }

    public int getDuracionDia() {
        return duracionDia;
    }

    public void setDuracionDia(int duracionDia) {
        this.duracionDia = duracionDia;
    }

    public String getIndicaciones() {
        return indicaciones;
    }

    public void setIndicaciones(String indicaciones) {
        this.indicaciones = indicaciones;
    }

    public int getCodigoConsulta() {
        return codigoConsulta;
    }

    public void setCodigoConsulta(int codigoConsulta) {
        this.codigoConsulta = codigoConsulta;
    }

    public int getCodigoMedicamento() {
        return codigoMedicamento;
    }

    public void setCodigoMedicamento(int codigoMedicamento) {
        this.codigoMedicamento = codigoMedicamento;
    }
    
    
}
