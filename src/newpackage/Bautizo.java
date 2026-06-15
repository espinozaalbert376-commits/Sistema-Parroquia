/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package newpackage;

import java.time.LocalDate;

public class Bautizo extends Constancia {
    private String padrino;
    private String madrina;

    public Bautizo(String idConstancia, LocalDate fechaEmision, LibroParroquial libro, 
                   Feligres feligres, Sacerdote sacerdote, String padrino, String madrina) {
        super(idConstancia, fechaEmision, libro, feligres, sacerdote);
        this.padrino = padrino;
        this.madrina = madrina;
    }

    public String getPadrino() { return padrino; }
    public void setPadrino(String padrino) { this.padrino = padrino; }
    public String getMadrina() { return madrina; }
    public void setMadrina(String madrina) { this.madrina = madrina; }

    @Override
    public String generarImpresion() {
        return "=== BAUTIZO ===\n" + "De: " + getFeligres().getNombres() + "\nPor: " + getSacerdote().getNombres();
    }
}