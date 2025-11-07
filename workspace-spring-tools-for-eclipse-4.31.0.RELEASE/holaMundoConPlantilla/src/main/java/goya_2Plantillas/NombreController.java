package goya_2Plantillas;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class NombreController {

    // Muestra el formulario
    @GetMapping("/")
    public String formulario() {
        return "index";
    }

    // Recibe el nombre del formulario y lo muestra
    @PostMapping("/saludar")
    public String saludar(@RequestParam String nombre, Model model) {
        model.addAttribute("nombre", nombre);
        return "resultado";
    }
}
