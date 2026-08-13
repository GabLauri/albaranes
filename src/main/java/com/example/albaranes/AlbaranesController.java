package com.example.albaranes;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AlbaranesController {

    @GetMapping("/")
    public String inicio() {
        return "Sistema de gestión de albaranes";
    }
}