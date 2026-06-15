/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package newpackage;

import java.time.LocalDate;

public class PrimeraComunion extends Constancia {
    private Catequista catequista;
    private String lugarPreparacion;

    public PrimeraComunion(String idConstancia, LocalDate fechaEmision, LibroParroquial libro, 
                           Feligres feligres, Sacerdote sacerdote, Catequista catequista, String lugarPreparacion) {
        super(idConstancia, fechaEmision, libro, feligres, sacerdote);
        this.catequista = catequista;
        this.lugarPreparacion = lugarPreparacion;
    }

    public Catequista getCatequista() { return catequista; }
    public void setCatequista(Catequista catequista) { this.catequista = catequista; }
    public String getLugarPreparacion() { return lugarPreparacion; }
    public void setLugarPreparacion(String lugarPreparacion) { this.lugarPreparacion = lugarPreparacion; }

    @Override
    public String generarImpresion() {
        return "=== PRIMERA COMUNIÓN ===\n" + "De: " + getFeligres().getNombres() + "\nPreparador: " + catequista.getNombres();
    }
}