/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package newpackage;

import java.time.LocalDate;

public class Matrimonio extends Constancia {
    private Feligres conyuge;
    private String testigo1;
    private String testigo2;

    public Matrimonio(String idConstancia, LocalDate fechaEmision, LibroParroquial libro, 
                      Feligres feligres, Sacerdote sacerdote, Feligres conyuge, String testigo1, String testigo2) {
        super(idConstancia, fechaEmision, libro, feligres, sacerdote);
        this.conyuge = conyuge;
        this.testigo1 = testigo1;
        this.testigo2 = testigo2;
    }

    public Feligres getConyuge() { return conyuge; }
    public void setConyuge(Feligres conyuge) { this.conyuge = conyuge; }
    public String getTestigo1() { return testigo1; }
    public void setTestigo1(String testigo1) { this.testigo1 = testigo1; }
    public String getTestigo2() { return testigo2; }
    public void setTestigo2(String testigo2) { this.testigo2 = testigo2; }

    @Override
    public String generarImpresion() {
        return "=== MATRIMONIO ===\n" + "Contrayentes: " + getFeligres().getNombres() + " y " + conyuge.getNombres();
    }
}