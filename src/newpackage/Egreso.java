/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package newpackage;

import java.time.LocalDate;

public class Egreso extends Transaccion {
    private String tipoEgreso; 

    public Egreso(String codigoTransaccion, LocalDate fecha, double monto, String concepto, String tipoEgreso) {
        super(codigoTransaccion, fecha, monto, concepto);
        this.tipoEgreso = tipoEgreso;
    }

    public String getTipoEgreso() { return tipoEgreso; }
    public void setTipoEgreso(String tipoEgreso) { this.tipoEgreso = tipoEgreso; }

    @Override
    public String mostrarDetalleTransaccion() {
        return "[-] EGRESO | S/." + getMonto() + " | Concepto: " + getConcepto();
    }
}