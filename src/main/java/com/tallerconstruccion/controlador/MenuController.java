package com.tallerconstruccion.controlador;

import java.util.List;
import java.util.Map;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.User;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class MenuController {

    @GetMapping("/")
    public String mostrarMenu(@AuthenticationPrincipal User usuario, Model modelo) {

        // Si el usuario no está autenticado, redirige al login
        if (usuario == null) {
            return "redirect:/login";
        }

        // Agregamos el nombre del usuario autenticado
        modelo.addAttribute("username", usuario.getUsername());

        // Lista de productos del menú
        List<Map<String, String>> productos = List.of(
            Map.of("nombre", "Pizza Margarita",
                   "descripcion", "Clásica pizza italiana con salsa de tomate, mozzarella y albahaca fresca.",
                   "precio", "$24.000",
                   "imagen", "/img/margarita.jpg"),

            Map.of("nombre", "Pizza Pepperoni",
                   "descripcion", "Cubierta con rodajas de pepperoni y queso fundido sobre base crujiente.",
                   "precio", "$28.000",
                   "imagen", "/img/pepperoni.jpg"),

            Map.of("nombre", "Pizza Cuatro Quesos",
                   "descripcion", "Combinación irresistible de mozzarella, gorgonzola, parmesano y cheddar.",
                   "precio", "$30.000",
                   "imagen", "/img/cuatroquesos.jpg"),

            Map.of("nombre", "Pizza Hawaiana",
                   "descripcion", "Salsa de tomate, jamón y trozos de piña que aportan un sabor dulce y salado.",
                   "precio", "$27.000",
                   "imagen", "/img/hawaiana.jpg"),

            Map.of("nombre", "Pizza Vegetariana",
                   "descripcion", "Con pimientos, champiñones, aceitunas, cebolla y queso mozzarella.",
                   "precio", "$26.000",
                   "imagen", "/img/vegetariana.jpg")
        );

        // Información institucional
        String quienesSomos = "Somos una pizzería artesanal comprometida con ofrecer sabores auténticos, ingredientes frescos y una experiencia única para cada cliente.";
        String mision = "Brindar pizzas de alta calidad elaboradas con pasión, destacando el sabor y la tradición italiana.";
        String vision = "Ser reconocidos como la pizzería favorita de la ciudad, destacando por la excelencia en sabor, servicio y ambiente.";

        // Pasamos los datos al modelo
        modelo.addAttribute("productos", productos);
        modelo.addAttribute("quienesSomos", quienesSomos);
        modelo.addAttribute("mision", mision);
        modelo.addAttribute("vision", vision);

        // Retorna la vista del menú (menu.html)
        return "menu";
    }
}
