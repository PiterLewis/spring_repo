package com.schedulepractice.controllers;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping
public class Controller {

    private final String message = "Bienvenido a nuestra mainScreen";

    @GetMapping("/acceso")
    public String concederInfoAcceso() throws InterruptedException{
        return message;
    }
}
