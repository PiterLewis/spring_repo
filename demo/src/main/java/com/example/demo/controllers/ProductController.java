package com.example.demo.controllers;

import com.example.demo.models.Productos;
import com.example.demo.services.ProductoServicios;
import com.example.demo.services.Productos_Services_Imp;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController()
@RequestMapping("/api")
public class ProductController {

    @Autowired
    private ProductoServicios servicio;

    @GetMapping()

    public List<Productos> ListaProductos(){
        return servicio.findAll();
    }

    @GetMapping("/{idProducto}")
    public Productos mostrar(@PathVariable int idProducto){
        return this.servicio.buscaId((long) idProducto);
    }
}
