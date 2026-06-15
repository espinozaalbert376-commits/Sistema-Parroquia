/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package newpackage;

import java.time.LocalDate;

public abstract class Transaccion {
    private String codigoTransaccion;
    private LocalDate fecha;
    private double monto;
    private String concepto;

    public Transaccion(String codigoTransaccion, LocalDate fecha, double monto, String concepto) {
        this.codigoTransaccion = codigoTransaccion;
        this.fecha = fecha;
        this.monto = monto;
        this.concepto = concepto;
    }

    public String getCodigoTransaccion() { return codigoTransaccion; }
    public void setCodigoTransaccion(String codigoTransaccion) { this.codigoTransaccion = codigoTransaccion; }
    public LocalDate getFecha() { return fecha; }
    public void setFecha(LocalDate fecha) { this.fecha = fecha; }
    public double getMonto() { return monto; }
    public void setMonto(double monto) { this.monto = monto; }
    public String getConcepto() { return concepto; }
    public void setConcepto(String concepto) { this.concepto = concepto; }

    public abstract String mostrarDetalleTransaccion();
}