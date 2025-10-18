/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.tallerconstruccion.controlador;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.User;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

/**
 *
 * @author juanes
 */

@Controller
public class DashboardControlador {

    @GetMapping("/dashboard")
    public String dashboard(@AuthenticationPrincipal User usuario, Model modelo) {
        if (usuario == null) {
            return "redirect:/login";
        }

        modelo.addAttribute("username", usuario.getUsername());
        return "dashboard";
    }
}
