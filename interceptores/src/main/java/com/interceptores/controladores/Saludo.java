package com.interceptores.controladores;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping
public class Saludo {
    @GetMapping("/saludo")
    public String saludar() throws InterruptedException{
        Thread.sleep(0);
        return "Saludos a todos";
    }
}
