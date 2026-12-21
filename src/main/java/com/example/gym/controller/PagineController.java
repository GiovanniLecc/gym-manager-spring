package com.example.gym.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PagineController {

    @GetMapping({"/dashboard", "/clienti", "/corsi"})
    public String paginaAngular() {
        return "forward:/index.html";
    }
}
