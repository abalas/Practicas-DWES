package sirviendoContenidoWeb;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class FormularioPractica2ThymeleafApplication {

  @GetMapping("/saludo")
  public String greetingForm(Model model) {
    model.addAttribute("saludo", new Saludo());
    return "saludo";
  }

  @PostMapping("/saludo")
  public String greetingSubmit(Saludo saludo, Model model) {
    //model.addAttribute("saludos", saludo);
    return "resultado";
  }

}