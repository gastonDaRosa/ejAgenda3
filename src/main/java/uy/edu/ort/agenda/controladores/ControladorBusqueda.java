package uy.edu.ort.agenda.controladores;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.SessionAttribute;

import uy.edu.ort.agenda.dominio.Agenda;
import uy.edu.ort.agenda.dominio.Contacto;
import uy.edu.ort.agenda.dominio.Sesion;
import uy.edu.ort.agenda.dtos.AgendaDto;
import uy.edu.ort.agenda.excepciones.AgendaException;
import uy.edu.ort.agenda.utils.Respuesta;

import java.util.List;

import org.springframework.context.annotation.Scope;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@RestController
@RequestMapping("/busqueda")
@Scope("session")
public class ControladorBusqueda {

     private Agenda agenda;

     @GetMapping("/vistaConectada")
    public List<Respuesta> inicializarVista(@SessionAttribute(name = "sesion",required=false) Sesion sesion){


        if (sesion == null) {
             // Manejar el caso en que el usuario no está en la sesión pide redireccionar a la página de login
             return Respuesta.lista(new Respuesta("usuarioNoAutenticado", "login.html"));
         }
        agenda = sesion.getUsuario().getAgenda();
       
        return Respuesta.lista(titulo());
        
    }
    @PostMapping("/buscar")
    public List<Respuesta> buscarContactos(@RequestParam String filtro) throws AgendaException {

      if(filtro.isBlank()) throw new AgendaException("Ingrese un texto de busqueda"); 
      List<Contacto> lista = agenda.buscar(filtro);
      List<Respuesta> respuestas = Respuesta.lista(resultado(lista));
     
      return respuestas;
    }
   
    private Respuesta resultado(List<Contacto> contactos){

            return new Respuesta("resultado", new AgendaDto(contactos,contactos.size()));
    }
  
     private Respuesta titulo(){
        return new Respuesta("titulo","Buscando en " + agenda.cantidadContactos() + " contactos.");
    }


}
