package com.example.demo.repositorios;

import com.example.demo.models.Productos;

import java.util.List;

public interface ProductoRepositorio {
    List<Productos> findAll();
    Productos buscaId(Long idProducto);

}
