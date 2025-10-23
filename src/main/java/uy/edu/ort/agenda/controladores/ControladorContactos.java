package uy.edu.ort.agenda.controladores;

import java.util.ArrayList;
import java.util.List;

import org.springframework.context.annotation.Scope;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.SessionAttribute;


import uy.edu.ort.agenda.dominio.Agenda;
import uy.edu.ort.agenda.dominio.Contacto;
import uy.edu.ort.agenda.dominio.Sesion;
import uy.edu.ort.agenda.dominio.TipoContacto;
import uy.edu.ort.agenda.dtos.AgendaDto;
import uy.edu.ort.agenda.dtos.TipoContactoDto;
import uy.edu.ort.agenda.excepciones.AgendaException;
import uy.edu.ort.agenda.utils.Respuesta;
import uy.edu.ort.agenda.servicios.fachada.FachadaServicios;

@RestController
@RequestMapping("/contactos")
@Scope("session") // Define el alcance de la sesión para este controlador
public class ControladorContactos {

    private Agenda agenda;
    private List<TipoContacto> tiposContacto;

     @GetMapping("/vistaConectada")
    public List<Respuesta> inicializarVista(@SessionAttribute(name = "sesion", required = false) Sesion sesion){
        if (sesion == null) {
             // Manejar el caso en que el usuario no está en la sesión pide redireccionar a la página de login
             return Respuesta.lista(new Respuesta("usuarioNoAutenticado", "login.html"));
         }
        agenda = sesion.getUsuario().getAgenda();    
        return Respuesta.lista(tiposContacto(),agenda());
        
    }
    @PostMapping("/crearContacto")
    public List<Respuesta> crearContacto(@RequestParam String nombre, @RequestParam String telefono,@RequestParam int posTipoContacto) throws AgendaException {
        
      if(posTipoContacto<0) return Respuesta.lista(new Respuesta("error","Seleccione el tipo de contacto"));
      
       TipoContacto tc = tiposContacto.get(posTipoContacto);
       agenda.agregar(new Contacto(nombre, telefono, tc));
       return Respuesta.lista(agenda(), mensaje("Contacto creado con exito"), new Respuesta("limpiarFormulario",true));

    }

    private Respuesta agenda(){
        return new Respuesta("agenda",new AgendaDto(agenda));        
    }   


    private Respuesta tiposContacto(){

       tiposContacto = new ArrayList<TipoContacto>(FachadaServicios.getInstancia().getTiposContacto());

        List<TipoContactoDto> tiposDto = new ArrayList<TipoContactoDto>();
        
        for(TipoContacto tc:tiposContacto){
            tiposDto.add(new TipoContactoDto(tc));
        }
        return new Respuesta("tiposContacto", tiposDto);
    }

    private Respuesta mensaje(String msg){
        return new Respuesta("mensaje", msg);
    }   
}
