/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package newpackage;

import java.time.LocalDate;

public class Sacerdote extends Persona {
    private String fechaOrdenacion;
    private String cargo; 
    private boolean disponible;

    public Sacerdote(String dni, String nombres, String apellidos, LocalDate fechaNacimiento, 
                     String direccion, String telefono, String fechaOrdenacion, String cargo, boolean disponible) {
        super(dni, nombres, apellidos, fechaNacimiento, direccion, telefono);
        this.fechaOrdenacion = fechaOrdenacion;
        this.cargo = cargo;
        this.disponible = disponible;
    }

    public String getFechaOrdenacion() { return fechaOrdenacion; }
    public void setFechaOrdenacion(String fechaOrdenacion) { this.fechaOrdenacion = fechaOrdenacion; }
    public String getCargo() { return cargo; }
    public void setCargo(String cargo) { this.cargo = cargo; }
    public boolean isDisponible() { return disponible; }
    public void setDisponible(boolean disponible) { this.disponible = disponible; }

    @Override
    public String mostrarDetalles() {
        String estadoDisp = disponible ? "Sí" : "No";
        return "Sacerdote: " + getNombres() + " " + getApellidos() + " | Cargo: " + cargo + " | Disponible: " + estadoDisp;
    }
}