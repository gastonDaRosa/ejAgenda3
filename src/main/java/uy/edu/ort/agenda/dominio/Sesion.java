package uy.edu.ort.agenda.dominio;

import java.util.Date;

public class Sesion {
    
    private Date fechaIngreso = new Date();
    private UsuarioAgenda usuario;

    public Sesion(UsuarioAgenda usuario) {
        this.usuario = usuario;
    }

    public Date getFechaIngreso() {
        return fechaIngreso;
    }

    public UsuarioAgenda getUsuario() {
        return usuario;
    }
    
    
    
}
