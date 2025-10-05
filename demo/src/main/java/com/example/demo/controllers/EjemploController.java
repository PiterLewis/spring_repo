package com.example.demo.controllers;

import com.example.demo.models.Empleados;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;

import java.util.Arrays;
import java.util.List;

@Controller
public class EjemploController {

    @GetMapping("/detalles_info")

    public String info(Model model){
        Empleados empleado = new Empleados("Juan", "Rodriguez", "Gerente", "Calle 2, puerta 1", 24, 607182966, 1);
        model.addAttribute("Titulo", "server");
        model.addAttribute("empleado", empleado);
        return "detalles_info";
    }

    @ModelAttribute("Empleados")
    public List<Empleados> listaEmpleados(){
        return Arrays.asList(
                new Empleados("Maria", "Gonzalez", "Secretarias", "Calle Bergantin", 34, 691432218, 2)

        );
    }
}

