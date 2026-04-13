package com.biblioteca.servicio;

import com.biblioteca.modelo.Prestamo;
import com.biblioteca.modelo.Usuario;

public class UsuarioService {
    private Usuario[] usuarios;
    private int pos = 0;

    public UsuarioService() {
        this.usuarios = new Usuario[10];
    }

    public Usuario[] getUusarios(){
        return this.usuarios;
    }

    public void setUsuarios(Usuario [] usuarios){
        this.usuarios = usuarios;
    }

    public void agregarUsuarios(Prestamo prestamo, String id_user, String username, String user_email){
        Usuario usuario = new Usuario(prestamo, id_user, username, user_email);
        usuarios [pos] = usuario;
        pos++;
    }
}
