/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package newpackage;

import java.util.ArrayList;

public class GrupoCatequesis {
    private String nombreGrupo;
    private String horario;
    private String nivel;
    private Catequista catequistaAsignado;
    private ArrayList<Feligres> alumnos; 

    public GrupoCatequesis(String nombreGrupo, String horario, String nivel, Catequista catequistaAsignado) {
        this.nombreGrupo = nombreGrupo;
        this.horario = horario;
        this.nivel = nivel;
        this.catequistaAsignado = catequistaAsignado;
        this.alumnos = new ArrayList<>(); 
    }

    public String getNombreGrupo() { return nombreGrupo; }
    public void setNombreGrupo(String nombreGrupo) { this.nombreGrupo = nombreGrupo; }
    public String getHorario() { return horario; }
    public void setHorario(String horario) { this.horario = horario; }
    public String getNivel() { return nivel; }
    public void setNivel(String nivel) { this.nivel = nivel; }
    public Catequista getCatequistaAsignado() { return catequistaAsignado; }
    public void setCatequistaAsignado(Catequista catequistaAsignado) { this.catequistaAsignado = catequistaAsignado; }
    public ArrayList<Feligres> getAlumnos() { return alumnos; }

    public void agregarAlumno(Feligres alumno) { this.alumnos.add(alumno); }
    public void eliminarAlumno(Feligres alumno) { this.alumnos.remove(alumno); }

    public String mostrarDetalles() {
        return "Grupo: " + nombreGrupo + " | Nivel: " + nivel + " | Alumnos: " + alumnos.size();
    }
}