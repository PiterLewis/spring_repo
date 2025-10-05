package com.example.demo.controllers;

import com.example.demo.models.Empleados;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/variable")
public class PathVariableController {

    @GetMapping("/pagina1/{mensaje}")
        public ParametroDTO pagina1(@PathVariable String mensaje){
            ParametroDTO parametro1 = new ParametroDTO();
            parametro1.setInformacion(mensaje);
            System.out.println("El objeto tiene asignado esta info: " + parametro1.getInformacion());
            return parametro1;
        }

        @PostMapping("/solicitud")
        public Empleados crearEmpleado(@RequestBody Empleados empleado){
            return empleado;
        }

}
