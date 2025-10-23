package uy.edu.ort.agenda.dominio;

public class UsuarioAgenda extends Usuario {
    private Agenda agenda;


    public UsuarioAgenda(String nombre, String contrasenia, String nombreCompleto) {
        super(nombre, contrasenia,nombreCompleto);
        this.agenda = new Agenda();
        
    }

    public Agenda getAgenda() {
        return agenda;
    }
}

  
