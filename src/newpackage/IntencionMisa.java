/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package newpackage;

public class IntencionMisa {
    private String idIntencion;
    private String motivo; 
    private String aportante;
    private Misa misaAsociada; 

    public IntencionMisa(String idIntencion, String motivo, String aportante, Misa misaAsociada) {
        this.idIntencion = idIntencion;
        this.motivo = motivo;
        this.aportante = aportante;
        this.misaAsociada = misaAsociada;
    }

    public String getIdIntencion() { return idIntencion; }
    public void setIdIntencion(String idIntencion) { this.idIntencion = idIntencion; }
    public String getMotivo() { return motivo; }
    public void setMotivo(String motivo) { this.motivo = motivo; }
    public String getAportante() { return aportante; }
    public void setAportante(String aportante) { this.aportante = aportante; }
    public Misa getMisaAsociada() { return misaAsociada; }
    public void setMisaAsociada(Misa misaAsociada) { this.misaAsociada = misaAsociada; }
}