
package org.alanlacan.models;


public class Empleados {
    
    private int codigoEmpleado;
    private String nombreEmpleado;
    private String apellidoEmpleado;
    private String cargoEmpleado;
    private String telefonoEmpleado;
    private String correoEmpleado;
    public Empleados(){
    }
 
    public Empleados(int codigoEmpleado, String nombreEmpleado, String apellidoEmpleado, String cargoEmpleado, String telefonoEmpleado, String correoEmpleado) {
        this.codigoEmpleado = codigoEmpleado;
        this.nombreEmpleado = nombreEmpleado;
        this.apellidoEmpleado = apellidoEmpleado;
        this.cargoEmpleado = cargoEmpleado;
        this.telefonoEmpleado = telefonoEmpleado;
        this.correoEmpleado = correoEmpleado;
    }
 
    public int getCodigoEmpleado() {
        return codigoEmpleado;
    }
 
    public void setCodigoEmpleado(int codigoEmpleado) {
        this.codigoEmpleado = codigoEmpleado;
    }
 
    public String getNombreEmpleado() {
        return nombreEmpleado;
    }
 
    public void setNombreEmpleado(String nombreEmpleado) {
        this.nombreEmpleado = nombreEmpleado;
    }
 
    public String getApellidoEmpleado() {
        return apellidoEmpleado;
    }
 
    public void setApellidoEmpleado(String apellidoEmpleado) {
        this.apellidoEmpleado = apellidoEmpleado;
    }
 
    public String getCargoEmpleado() {
        return cargoEmpleado;
    }
 
    public void setCargoEmpleado(String cargoEmpleado) {
        this.cargoEmpleado = cargoEmpleado;
    }
 
    public String getTelefonoEmpleado() {
        return telefonoEmpleado;
    }
 
    public void setTelefonoEmpleado(String telefonoEmpleado) {
        this.telefonoEmpleado = telefonoEmpleado;
    }
 
    public String getCorreoEmpleado() {
        return correoEmpleado;
    }
 
    public void setCorreoEmpleado(String correoEmpleado) {
        this.correoEmpleado = correoEmpleado;
    }
}
