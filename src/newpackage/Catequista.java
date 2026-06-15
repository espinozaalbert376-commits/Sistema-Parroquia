/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package newpackage;

import java.time.LocalDate;
import java.time.Period;

public class Catequista extends Persona {
    private String especialidad; 
    private LocalDate fechaInicioServicio; 

    public Catequista(String dni, String nombres, String apellidos, LocalDate fechaNacimiento, 
                      String direccion, String telefono, String especialidad, LocalDate fechaInicioServicio) {
        super(dni, nombres, apellidos, fechaNacimiento, direccion, telefono);
        this.especialidad = especialidad;
        this.fechaInicioServicio = fechaInicioServicio;
    }

    public String getEspecialidad() { return especialidad; }
    public void setEspecialidad(String especialidad) { this.especialidad = especialidad; }
    public LocalDate getFechaInicioServicio() { return fechaInicioServicio; }
    public void setFechaInicioServicio(LocalDate fechaInicioServicio) { this.fechaInicioServicio = fechaInicioServicio; }

    public int calcularAnosServicio() {
        return Period.between(this.fechaInicioServicio, LocalDate.now()).getYears();
    }

    @Override
    public String mostrarDetalles() {
        return "Catequista: " + getNombres() + " " + getApellidos() + 
               " | Especialidad: " + especialidad + 
               " | Años de servicio: " + calcularAnosServicio(); 
    }
}