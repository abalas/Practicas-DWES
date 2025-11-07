package com.example.demo;

import jakarta.validation.Valid;

import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.config.annotation.ViewControllerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;


@Controller
public class ControladorWeb implements WebMvcConfigurer {

	@Override
	public void addViewControllers(ViewControllerRegistry registry) {
		registry.addViewController("/resultado").setViewName("resultado");
	}

	@GetMapping("/")
	public String showForm(FormularioPersona formularioPersona) {
		return "formulario";
	}

	@PostMapping("/")
	public String checkPersonInfo(@Valid FormularioPersona formularioPersona, BindingResult bindingResult) {

		if (bindingResult.hasErrors()) {
			return "formulario";
		}

		return "redirect:/resultado";
	}
}