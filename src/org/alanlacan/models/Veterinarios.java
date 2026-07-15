package org.alanlacan.models;

import java.time.LocalDate;

public class Veterinarios {
    private int codigoVeterinario;
    private String nombreVeterinario;
    private String apellidoVeterinario;
    private String especialidadVeterinario;
    private String telefonoVeterinario;
    private String correoVeterinario;
    private LocalDate fechaIngreso;
    private String estado;

    public Veterinarios() {
    }

    public Veterinarios(int codigoVeterinario, String nombreVeterinario, String apellidoVeterinario, String especialidadVeterinario, String telefonoVeterinario, String correoVeterinario, LocalDate fechaIngreso, String estado) {
        this.codigoVeterinario = codigoVeterinario;
        this.nombreVeterinario = nombreVeterinario;
        this.apellidoVeterinario = apellidoVeterinario;
        this.especialidadVeterinario = especialidadVeterinario;
        this.telefonoVeterinario = telefonoVeterinario;
        this.correoVeterinario = correoVeterinario;
        this.fechaIngreso = fechaIngreso;
        this.estado = estado;
    }

    public int getCodigoVeterinario() {
        return codigoVeterinario;
    }

    public void setCodigoVeterinario(int codigoVeterinario) {
        this.codigoVeterinario = codigoVeterinario;
    }

    public String getNombreVeterinario() {
        return nombreVeterinario;
    }

    public void setNombreVeterinario(String nombreVeterinario) {
        this.nombreVeterinario = nombreVeterinario;
    }

    public String getApellidoVeterinario() {
        return apellidoVeterinario;
    }

    public void setApellidoVeterinario(String apellidoVeterinario) {
        this.apellidoVeterinario = apellidoVeterinario;
    }

    public String getEspecialidadVeterinario() {
        return especialidadVeterinario;
    }

    public void setEspecialidadVeterinario(String especialidadVeterinario) {
        this.especialidadVeterinario = especialidadVeterinario;
    }

    public String getTelefonoVeterinario() {
        return telefonoVeterinario;
    }

    public void setTelefonoVeterinario(String telefonoVeterinario) {
        this.telefonoVeterinario = telefonoVeterinario;
    }

    public String getCorreoVeterinario() {
        return correoVeterinario;
    }

    public void setCorreoVeterinario(String correoVeterinario) {
        this.correoVeterinario = correoVeterinario;
    }

    public LocalDate getFechaIngreso() {
        return fechaIngreso;
    }

    public void setFechaIngreso(LocalDate fechaIngreso) {
        this.fechaIngreso = fechaIngreso;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    
}
