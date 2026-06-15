/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package newpackage;

import java.time.LocalDate;
import java.time.LocalTime;

public class Misa {
    private String idMisa;
    private LocalDate fecha;
    private LocalTime hora; 
    private Sacerdote celebrante;

    public Misa(String idMisa, LocalDate fecha, LocalTime hora, Sacerdote celebrante) {
        this.idMisa = idMisa;
        this.fecha = fecha;
        this.hora = hora;
        this.celebrante = celebrante;
    }

    public String getIdMisa() { return idMisa; }
    public void setIdMisa(String idMisa) { this.idMisa = idMisa; }
    public LocalDate getFecha() { return fecha; }
    public void setFecha(LocalDate fecha) { this.fecha = fecha; }
    public LocalTime getHora() { return hora; }
    public void setHora(LocalTime hora) { this.hora = hora; }
    public Sacerdote getCelebrante() { return celebrante; }
    public void setCelebrante(Sacerdote celebrante) { this.celebrante = celebrante; }

    public String mostrarDetalles() {
        return "Misa el " + fecha.toString() + " a las " + hora.toString() + " | Oficia: " + celebrante.getNombres();
    }
}