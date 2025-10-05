package com.hibernate2.controladores;

import com.hibernate2.entidades.Persona;
import com.hibernate2.repositorios.RepositorioPersona;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/personas")
public class PersonaController {

    @Autowired
    private RepositorioPersona repositorio;

    @GetMapping
    public List<Persona> consulta(){
        return (List<Persona>) repositorio.findAll();
    }
}
