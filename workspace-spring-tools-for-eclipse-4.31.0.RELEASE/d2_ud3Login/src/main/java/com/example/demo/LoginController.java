package com.example.demo;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class LoginController {

    private final String USERNAME = "user";
    private final String PASSWORD = "1234";

    @GetMapping("/")
    public String loginForm() {
        return "login";
    }

    @PostMapping("/login")
    public String loginSubmit(@RequestParam("username") String username,
                              @RequestParam("password") String password,
                              Model model) {
        if (USERNAME.equals(username) && PASSWORD.equals(password)) {
            model.addAttribute("username", username);
            return "page1";
        } else {
            model.addAttribute("error", "Usuario o contraseña incorrectos");
            return "login";
        }
    }

    @GetMapping("/page1")
    public String page1(@RequestParam(value = "username", required = false) String username, Model model) {
        model.addAttribute("username", username);
        return "page1";
    }

    @GetMapping("/page2")
    public String page2(@RequestParam(value = "username", required = false) String username, Model model) {
        model.addAttribute("username", username);
        return "page2";
    }
}

