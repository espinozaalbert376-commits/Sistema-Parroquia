/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package newpackage;

public class LibroParroquial {
    private int numeroTomo;
    private int numeroFolio;
    private int numeroPartida;

    public LibroParroquial(int numeroTomo, int numeroFolio, int numeroPartida) {
        this.numeroTomo = numeroTomo;
        this.numeroFolio = numeroFolio;
        this.numeroPartida = numeroPartida;
    }

    public int getNumeroTomo() { return numeroTomo; }
    public void setNumeroTomo(int numeroTomo) { this.numeroTomo = numeroTomo; }
    public int getNumeroFolio() { return numeroFolio; }
    public void setNumeroFolio(int numeroFolio) { this.numeroFolio = numeroFolio; }
    public int getNumeroPartida() { return numeroPartida; }
    public void setNumeroPartida(int numeroPartida) { this.numeroPartida = numeroPartida; }
}