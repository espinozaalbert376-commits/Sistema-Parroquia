/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package newpackage;

import java.io.File;
import java.util.ArrayList;

public class GestorDeArchivos {
    private String rutaDirectorio;

    public GestorDeArchivos(String rutaDirectorio) {
        this.rutaDirectorio = rutaDirectorio;
    }

    public boolean guardarObjetos(String nombreArchivo, ArrayList<Object> listaObjetos) {
        // TODO: Implementar serialización con ObjectOutputStream
        System.out.println("Guardando " + nombreArchivo);
        return true; 
    }

    public ArrayList<Object> cargarObjetos(String nombreArchivo) {
        // TODO: Implementar deserialización con ObjectInputStream
        System.out.println("Cargando datos desde " + nombreArchivo);
        return new ArrayList<>(); 
    }

    public boolean verificarExistencia(String nombreArchivo) {
        File archivo = new File(rutaDirectorio + "/" + nombreArchivo);
        return archivo.exists();
    }
}