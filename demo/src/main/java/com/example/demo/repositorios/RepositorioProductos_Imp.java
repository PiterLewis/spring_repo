package com.example.demo.repositorios;

import com.example.demo.models.Productos;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Repository;

import java.util.Arrays;
import java.util.List;

@Repository
public class RepositorioProductos_Imp implements ProductoRepositorio{
    List<Productos> datos;

    public RepositorioProductos_Imp(){
        this.datos = Arrays.asList(
                new Productos(001L, "Disco ssd 1TB", 500),
                new Productos(002L, "Memoria USB 20 GB", 100),
                new Productos(003L, "Mouse Logitec Roto", 0),
                new Productos(004L, "Monitor AOC 20 plg", 120)
        );
    }


    public List<Productos> findAll(){
        return datos;
    }

    public Productos buscaId(Long idProducto){
        return datos.stream()
                .filter(p-> p.getIdProducto()
                        .equals(idProducto)).findFirst().orElse(null);
    }
}
