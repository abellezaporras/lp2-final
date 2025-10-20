package com.project.clinica.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.SessionAttributes;

import com.project.clinica.entity.Enlace;
import com.project.clinica.entity.Usuario;
import com.project.clinica.services.UsuarioServices;



@SessionAttributes({"datosUsuario","ENLACES","CODIGOUSUARIO"})
@Controller
@RequestMapping("/usuario")
public class UsuarioController {
	
	private final UsuarioServices servicio;

    public UsuarioController(UsuarioServices servicio) {
        this.servicio = servicio;
    }

    @RequestMapping("/login")
    public String login() {
        return "login";
    }

    @RequestMapping("/intranet")
    public String intranet(Authentication auth, Model model) {
        String vLogin = auth.getName();
        Usuario bean = servicio.validarSesion(vLogin);

        //model.addAttribute("datosUsuario", bean.getApellido() + " " + bean.getNombre());
        model.addAttribute("datosUsuario", "aaa");
        model.addAttribute("ROL", bean.getRol().getDescripcion());
        return "intranet";
    }
}
