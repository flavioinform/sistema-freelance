package com.springback.backend.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeControler {
@GetMapping("/")
    public String home() {
        return "¡El backend está funcionando correctamente!";
    }
}
