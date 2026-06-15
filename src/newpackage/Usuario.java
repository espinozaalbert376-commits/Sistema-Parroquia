/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package newpackage;

public class Usuario {
    private String username;
    private String password;
    private Rol rolAsignado;
    private Persona perfilPersona; 

    public Usuario(String username, String password, Rol rolAsignado, Persona perfilPersona) {
        this.username = username;
        this.password = password;
        this.rolAsignado = rolAsignado;
        this.perfilPersona = perfilPersona;
    }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    public Rol getRolAsignado() { return rolAsignado; }
    public void setRolAsignado(Rol rolAsignado) { this.rolAsignado = rolAsignado; }
    public Persona getPerfilPersona() { return perfilPersona; }
    public void setPerfilPersona(Persona perfilPersona) { this.perfilPersona = perfilPersona; }

    public boolean iniciarSesion(String user, String pass) {
        return this.username.equals(user) && this.password.equals(pass);
    }

    public void cambiarPassword(String nuevaPass) {
        this.password = nuevaPass;
    }
}