/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package models;

/**
 * @author Juana Alexandra Contreras Mendez
 * @author Jorge Armando González Oropeza
 * Clase que representa un usuario del sistema. 
 */
public class Usuario {

    // Nombre de usuario
    private String username;

    // Contraseña del usuario
    private String password;

    /**
     * Constructor de la clase Usuario.
     */
    public Usuario(String username, String password) {
        this.username = username;
        this.password = password;
    }

    /**
     * Valida si el usuario y contraseña son correctos.
     */
    public boolean validarUsuario(String user, String pass) {
        return this.username.equals(user) && this.password.equals(pass);
    }

    /**
     * Obtiene el nombre de usuario.
     */
    public String getUsername() {
        return username;
    }
}
