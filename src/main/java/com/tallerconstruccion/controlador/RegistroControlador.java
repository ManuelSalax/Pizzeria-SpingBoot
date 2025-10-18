package com.tallerconstruccion.controlador;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.tallerconstruccion.servicio.UsuarioServicio;
import com.tallerconstruccion.servicio.UsuarioServicio.UsuarioRegistro;

@Controller
public class RegistroControlador {

    private final UsuarioServicio usuarioServicio;

    public RegistroControlador(UsuarioServicio usuarioServicio) {
        this.usuarioServicio = usuarioServicio;
    }

    @GetMapping("/registro")
    public String mostrarFormularioRegistro(Model model) {
        model.addAttribute("usuario", new UsuarioRegistro("", "", "ROLE_USER"));
        return "registro";
    }

    @PostMapping("/registro")
    public String registrarUsuario(@ModelAttribute UsuarioRegistro usuario, Model model) {
        boolean creado = usuarioServicio.registrarUsuario(usuario);
        if (creado) {
            model.addAttribute("exito", "Usuario registrado correctamente. Ahora puede iniciar sesión.");
            return "login";
        } else {
            model.addAttribute("error", "El nombre de usuario ya existe.");
            return "registro";
        }
    }
}
