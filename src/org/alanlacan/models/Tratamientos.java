
package org.alanlacan.models;
import java.time.LocalDate;

public class Tratamientos {
    private int codigoTratamiento;
    private String descripcion;
    private LocalDate fechaInicio;
    private LocalDate fechaFin;
    private String medicamentosIndicados;
    private int codigoConsulta;

    public Tratamientos() {
    }

    public Tratamientos(int codigoTratamiento, String descripcion, LocalDate fechaInicio, LocalDate fechaFin, String medicamentosIndicados, int codigoConsulta) {
        this.codigoTratamiento = codigoTratamiento;
        this.descripcion = descripcion;
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
        this.medicamentosIndicados = medicamentosIndicados;
        this.codigoConsulta = codigoConsulta;
    }

    public int getCodigoTratamiento() {
        return codigoTratamiento;
    }

    public void setCodigoTratamiento(int codigoTratamiento) {
        this.codigoTratamiento = codigoTratamiento;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public LocalDate getFechaInicio() {
        return fechaInicio;
    }

    public void setFechaInicio(LocalDate fechaInicio) {
        this.fechaInicio = fechaInicio;
    }

    public LocalDate getFechaFin() {
        return fechaFin;
    }

    public void setFechaFin(LocalDate fechaFin) {
        this.fechaFin = fechaFin;
    }

    public String getMedicamentosIndicados() {
        return medicamentosIndicados;
    }

    public void setMedicamentosIndicados(String medicamentosIndicados) {
        this.medicamentosIndicados = medicamentosIndicados;
    }

    public int getCodigoConsulta() {
        return codigoConsulta;
    }

    public void setCodigoConsulta(int codigoConsulta) {
        this.codigoConsulta = codigoConsulta;
    }

    

    
    
    
}
