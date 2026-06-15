/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package newpackage;

import java.time.LocalDate;

public class Confirmacion extends Constancia {
    private String padrino;
    private String madrina;
    private String obispo;

    public Confirmacion(String idConstancia, LocalDate fechaEmision, LibroParroquial libro, 
                        Feligres feligres, Sacerdote sacerdote, String padrino, String madrina, String obispo) {
        super(idConstancia, fechaEmision, libro, feligres, sacerdote);
        this.padrino = padrino;
        this.madrina = madrina;
        this.obispo = obispo;
    }

    public String getPadrino() { return padrino; }
    public void setPadrino(String padrino) { this.padrino = padrino; }
    public String getMadrina() { return madrina; }
    public void setMadrina(String madrina) { this.madrina = madrina; }
    public String getObispo() { return obispo; }
    public void setObispo(String obispo) { this.obispo = obispo; }

    @Override
    public String generarImpresion() {
        return "=== CONFIRMACIÓN ===\n" + "De: " + getFeligres().getNombres() + "\nObispo: " + obispo;
    }
}