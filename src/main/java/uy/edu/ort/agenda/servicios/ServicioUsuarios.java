package uy.edu.ort.agenda.servicios;

import java.util.ArrayList;
import java.util.List;

import uy.edu.ort.agenda.dominio.Administrador;
import uy.edu.ort.agenda.dominio.Sesion;
import uy.edu.ort.agenda.dominio.Usuario;
import uy.edu.ort.agenda.dominio.UsuarioAgenda;
import uy.edu.ort.agenda.excepciones.AgendaException;

public class ServicioUsuarios {
    private List<UsuarioAgenda> usuarios;
    private List<Administrador> administradores;
    private ArrayList<Sesion> sesiones = new ArrayList();
    
    public ServicioUsuarios() {
        this.usuarios = new ArrayList<>();
        this.administradores = new ArrayList<>();
    }

    public void agregar(UsuarioAgenda usuario) {
        usuarios.add(usuario);
    }

    public void agregar(Administrador usuario) {
        administradores.add(usuario);
    }

    private Usuario login(String nom, String pwd, List lista){
        Usuario usuario;
        for(Object o:lista){
            usuario = (Usuario)o;
            if(usuario.getNombre().equals(nom) && usuario.coincideContrasenia(pwd)){
                return usuario;
            }
        }
        return null;
    }

    public Sesion loginAgenda(String nombre, String contrasenia) throws AgendaException{
        Sesion sesion = null;
       UsuarioAgenda usuario = (UsuarioAgenda) login(nombre, contrasenia, usuarios);
       if(usuario!=null){
           sesion = new Sesion(usuario);
           sesiones.add(sesion);
           return sesion;
          
       }
       
        throw new AgendaException("Usuario y/o contraseña incorrectos");
    }

     public Administrador loginAdministrador(String nombre, String contrasenia) throws AgendaException{
        
        Administrador usuario = (Administrador) login(nombre, contrasenia, administradores);
        if(usuario!=null){
            return usuario;
        }        
        throw new AgendaException("Usuario y/o contraseña incorrectos");
    }

    public List<Sesion> getSesiones() {
        return sesiones;
    }

     public void logout(Sesion s){
        sesiones.remove(s);
       
    }
}
