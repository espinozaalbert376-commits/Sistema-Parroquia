/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package newpackage;

import java.util.ArrayList;

public class CajaParroquial {
    private ArrayList<Transaccion> historialTransacciones;

    public CajaParroquial() {
        this.historialTransacciones = new ArrayList<>();
    }

    public void registrarTransaccion(Transaccion transaccion) {
        historialTransacciones.add(transaccion);
    }

    public double calcularTotalIngresos() {
        double total = 0;
        for (Transaccion t : historialTransacciones) {
            if (t instanceof Ingreso) {
                total += t.getMonto();
            }
        }
        return total;
    }

    public double calcularTotalEgresos() {
        double total = 0;
        for (Transaccion t : historialTransacciones) {
            if (t instanceof Egreso) {
                total += t.getMonto();
            }
        }
        return total;
    }

    public double getSaldoActual() {
        return calcularTotalIngresos() - calcularTotalEgresos();
    }
}