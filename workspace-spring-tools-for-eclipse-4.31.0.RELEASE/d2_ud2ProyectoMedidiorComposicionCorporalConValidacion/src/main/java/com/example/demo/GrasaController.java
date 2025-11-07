package com.example.demo;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class GrasaController {

    private CalculadoraGrasa calculadoraGrasa = new CalculadoraGrasa();

    @GetMapping("/")
    public String mostrarFormulario(Model model) {
        model.addAttribute("datosFormulario", new DatosFormulario());
        return "formulario";
    }

    @PostMapping("/calcular")
    public String calcular(@ModelAttribute DatosFormulario datos, Model model) {
        double resultado = calculadoraGrasa.calcularGrasaCorporal(
                datos.getPeso(),
                datos.getEstatura(),
                datos.getEdad(),
                datos.getGenero()
        );

        String clasificacion = calculadoraGrasa.clasificar(resultado);

        model.addAttribute("resultado",resultado);
        model.addAttribute("clasificacion", clasificacion);

        return "resultado";
    }


}
