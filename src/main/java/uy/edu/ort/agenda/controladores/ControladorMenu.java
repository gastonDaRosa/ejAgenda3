package uy.edu.ort.agenda.controladores;

import java.util.List;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.SessionAttribute;

import uy.edu.ort.agenda.dominio.Sesion;
import uy.edu.ort.agenda.utils.Respuesta;

@RestController
@RequestMapping("/menuAgenda")
public class ControladorMenu {
    @GetMapping("/vistaConectada")
    public List<Respuesta> inicializarVista(@SessionAttribute(name = "sesion", required=false) Sesion sesion){
        if (sesion== null) {
             // Manejar el caso en que el usuario no está en la sesión pide redireccionar a la página de login
             return Respuesta.lista(new Respuesta("usuarioNoAutenticado", "loginAgenda.html"));
         }
         return Respuesta.lista(new Respuesta("nombreCompleto", sesion.getUsuario().getNombreCompleto()));
        
    }

 

}
