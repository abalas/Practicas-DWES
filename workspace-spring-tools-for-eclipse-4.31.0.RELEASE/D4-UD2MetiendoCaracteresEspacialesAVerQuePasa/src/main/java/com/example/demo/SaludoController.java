package com.example.demo;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class SaludoController {

    // Muestra el formulario
    @GetMapping("/")
    public String formulario() {
        return "index";
    }

    @PostMapping("/saludar")
    public String saludarPost(@RequestParam("nombre") String nombre, Model model) {
        model.addAttribute("nombre", nombre);
        return "resultado";
    }

    @GetMapping("/saludar")
    public String saludarGet(@RequestParam("nombre") String nombre, Model model) {
        model.addAttribute("nombre", nombre);
        return "resultado";
    }

}
