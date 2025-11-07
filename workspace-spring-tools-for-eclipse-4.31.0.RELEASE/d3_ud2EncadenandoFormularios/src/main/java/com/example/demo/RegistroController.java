package com.example.demo;

import java.util.Map;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class RegistroController {

	@GetMapping("/")
	public String pantalla1() {
	    return "pantalla1";
	}
	
    @PostMapping("/pantalla2")
    public String pantalla2(@RequestParam Map<String,String> datos, Model model) {
        model.addAllAttributes(datos);
        return "pantalla2";
    }

    @PostMapping("/pantalla3")
    public String pantalla3(@RequestParam Map<String,String> datos, Model model) {
        model.addAllAttributes(datos);
        return "pantalla3";
    }

    @PostMapping("/resumen")
    public String resumen(@RequestParam Map<String,String> datos, Model model) {
        model.addAllAttributes(datos);
        return "resumen";
    }
}
