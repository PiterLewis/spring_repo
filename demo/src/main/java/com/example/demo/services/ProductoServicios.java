package com.example.demo.services;

import com.example.demo.models.Productos;

import java.util.List;

public interface ProductoServicios {
    List<Productos> findAll();
    Productos buscaId(Long idProducto);
}
