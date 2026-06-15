/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package newpackage;

import java.time.LocalDate;

public class Feligres extends Persona {
    private String fechaRegistro;
    private boolean estadoActivo;

    public Feligres(String dni, String nombres, String apellidos, LocalDate fechaNacimiento, 
                    String direccion, String telefono, String fechaRegistro, boolean estadoActivo) {
        super(dni, nombres, apellidos, fechaNacimiento, direccion, telefono);
        this.fechaRegistro = fechaRegistro;
        this.estadoActivo = estadoActivo;
    }

    public String getFechaRegistro() { return fechaRegistro; }
    public void setFechaRegistro(String fechaRegistro) { this.fechaRegistro = fechaRegistro; }
    public boolean isEstadoActivo() { return estadoActivo; }
    public void setEstadoActivo(boolean estadoActivo) { this.estadoActivo = estadoActivo; }

    @Override
    public String mostrarDetalles() {
        String estado = estadoActivo ? "Activo" : "Inactivo";
        return "Feligrés: " + getNombres() + " " + getApellidos() + " | DNI: " + getDni() + " | Estado: " + estado;
    }
}
