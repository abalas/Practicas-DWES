package com.example.demo;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
@RequestMapping("/hola")
public class MapeosHolaMundo {
	
	@RequestMapping
	@ResponseBody
	public String holaMundo(@RequestParam(name="nombre", required=false, defaultValue="Mundo") String nombre ) {
		/*if (nombre == null || nombre.isBlank()) {
			
		}*/
		return "Hola " + nombre;
	}
	
/*
	@GetMapping("/hola2")
	public String holaMundo2() {
		return "index.html";
	}
*/
}
