package com.biblioteca.modelo;

import java.util.Objects;

public class Usuario {
    private Prestamo prestamo;

    public Prestamo getPrestamo() {
        return prestamo;
    }

    // Declaración de atributos de la clase Usuario
    private String id_user;
    private String username;
    private String user_email;

    // Constructor vacío
    public Usuario() {
    }

    // Constructor con atributos de clase
    public Usuario(Prestamo prestamo, String id_user, String username, String user_email) {
        this.prestamo = prestamo;
        this.id_user = id_user;
        this.username = username;
        this.user_email = user_email;
    }

    // Métodos getter y setter
    public void setPrestamo(Prestamo prestamo) {
        this.prestamo = prestamo;
    }

    public String getId_user() {
        return id_user;
    }

    public void setId_user(String id_user) {
        this.id_user = id_user;
    }

    public String getUser_email() {
        return user_email;
    }

    public void setUser_email(String user_email) {
        this.user_email = user_email;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    // Métodos equals() y hashCode()
    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Usuario usuario = (Usuario) o;
        return Objects.equals(prestamo, usuario.prestamo) && Objects.equals(id_user, usuario.id_user) && Objects.equals(username, usuario.username) && Objects.equals(user_email, usuario.user_email);
    }

    @Override
    public int hashCode() {
        return Objects.hash(prestamo, id_user, username, user_email);
    }

    // Método toString
    @Override
    public String toString() {
        return "Usuario{" +
                "prestamo=" + prestamo +
                ", id_user='" + id_user + '\'' +
                ", username='" + username + '\'' +
                ", user_email='" + user_email + '\'' +
                '}';
    }
}
