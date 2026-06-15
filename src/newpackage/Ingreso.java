/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package newpackage;
import java.time.LocalDate;

public class Ingreso extends Transaccion {
    private String tipoIngreso; 

    public Ingreso(String codigoTransaccion, LocalDate fecha, double monto, String concepto, String tipoIngreso) {
        super(codigoTransaccion, fecha, monto, concepto);
        this.tipoIngreso = tipoIngreso;
    }

    public String getTipoIngreso() { return tipoIngreso; }
    public void setTipoIngreso(String tipoIngreso) { this.tipoIngreso = tipoIngreso; }

    @Override
    public String mostrarDetalleTransaccion() {
        return "[+] INGRESO | S/." + getMonto() + " | Concepto: " + getConcepto();
    }
}