package com.example.demo;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class SaludoController {

    // Muestra el formulario
    @GetMapping("/")
    public String mostrarFormulario() {
        return "formulario";
    }

    // Procesa el formulario
    @PostMapping("/saludar")
    public String saludar(@RequestParam("nombre") String nombre, Model model) {
        String mensaje = "¡Hola, " + nombre + "! Encantado de saludarte 😊";
        model.addAttribute("mensaje", mensaje);
        return "saludo"; // devuelve la vista saludo.html
    }
}
