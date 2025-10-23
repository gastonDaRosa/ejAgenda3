package uy.edu.ort.agenda.controladores;

import java.util.List;

import org.springframework.context.annotation.Scope;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import jakarta.servlet.http.HttpSession;
import uy.edu.ort.agenda.dominio.Administrador;
import uy.edu.ort.agenda.dominio.Sesion;
import uy.edu.ort.agenda.excepciones.AgendaException;
import uy.edu.ort.agenda.servicios.fachada.FachadaServicios;
import uy.edu.ort.agenda.utils.Respuesta;

@RestController
@RequestMapping("/acceso")

public class ControladorLogin {
    
    @PostMapping("/loginAgenda")
    public List<Respuesta> loginAgenda(HttpSession sesionHttp, @RequestParam String nombre, @RequestParam String contrasenia) throws AgendaException {

        Sesion sesion  = FachadaServicios.getInstancia().loginAgenda(nombre, contrasenia);
        sesionHttp.setAttribute("sesion", sesion);
        return Respuesta.lista(new Respuesta("loginExitoso", "menuAgenda.html"));
    }

    @PostMapping("/logoutAgenda")
    public List<Respuesta> logoutAgenda(HttpSession sesionHttp) {
        Sesion sesion = (Sesion) sesionHttp.getAttribute("sesion");
        if (sesion != null) {
            FachadaServicios.getInstancia().logout(sesion);
            sesionHttp.removeAttribute("sesion");
 
        }
        return Respuesta.lista(new Respuesta("usuarioNoAutenticado", "index.html"));
    }

     @PostMapping("/loginAdmin")
    public List<Respuesta> loginAdmin(HttpSession sesionHttp, @RequestParam String nombre, @RequestParam String contrasenia) throws AgendaException {

        Administrador usuarioLogueado  = FachadaServicios.getInstancia().loginAdministrador(nombre, contrasenia);
        sesionHttp.setAttribute("usuarioAdmin", usuarioLogueado);
        return Respuesta.lista(new Respuesta("loginExitoso", "menuAdmin.html"));
    }

        @PostMapping("/logoutAdmin")
    public List<Respuesta> logoutAdmin(HttpSession sesionHttp) {
        Administrador usuario = (Administrador) sesionHttp.getAttribute("usuarioAdmin");
        if (usuario != null) {
            sesionHttp.removeAttribute("usuarioAdmin");
            sesionHttp.invalidate();
        }
        return Respuesta.lista(new Respuesta("usuarioNoAutenticado", "index.html"));
    }
}
