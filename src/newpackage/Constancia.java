/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package newpackage;

import java.time.LocalDate;

public abstract class Constancia {
    private String idConstancia;
    private LocalDate fechaEmision;
    private LibroParroquial libro;
    private Feligres feligres;
    private Sacerdote sacerdote;

    public Constancia(String idConstancia, LocalDate fechaEmision, LibroParroquial libro, Feligres feligres, Sacerdote sacerdote) {
        this.idConstancia = idConstancia;
        this.fechaEmision = fechaEmision;
        this.libro = libro;
        this.feligres = feligres;
        this.sacerdote = sacerdote;
    }

    public String getIdConstancia() { return idConstancia; }
    public void setIdConstancia(String idConstancia) { this.idConstancia = idConstancia; }
    public LocalDate getFechaEmision() { return fechaEmision; }
    public void setFechaEmision(LocalDate fechaEmision) { this.fechaEmision = fechaEmision; }
    public LibroParroquial getLibro() { return libro; }
    public void setLibro(LibroParroquial libro) { this.libro = libro; }
    public Feligres getFeligres() { return feligres; }
    public void setFeligres(Feligres feligres) { this.feligres = feligres; }
    public Sacerdote getSacerdote() { return sacerdote; }
    public void setSacerdote(Sacerdote sacerdote) { this.sacerdote = sacerdote; }

    public abstract String generarImpresion();
}