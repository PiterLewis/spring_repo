package com.example.demo.controllers;

import com.example.demo.models.Empleados;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;


@RestController
@RequestMapping("/api")
public class EjemploRestController {

    @RequestMapping(path = "/detalles_info2", method = RequestMethod.GET)

    public Map<String, Object> info(){
        Empleados empleado1 = new Empleados("Juan", "Rodriguez", "Gerente", "Calle 2, puerta 1", 24, 607182966, 1);

        Map<String, Object> respuesta = new HashMap<>();
        respuesta.put("Empleado", empleado1);
        return respuesta;
    }
}

