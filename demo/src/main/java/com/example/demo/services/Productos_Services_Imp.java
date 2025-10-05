package com.example.demo.services;

import com.example.demo.models.Productos;
import com.example.demo.repositorios.ProductoRepositorio;
import com.example.demo.repositorios.RepositorioProductos_Imp;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class Productos_Services_Imp implements ProductoServicios {

    @Autowired
    private ProductoRepositorio repositorio;
    //private RepositorioProductos_Imp repositorio = new RepositorioProductos_Imp(); Esto nos lo ahorramos al inyectar dependencias auto con autowired


    @Override
    public List<Productos> findAll(){

        return repositorio.findAll().stream().map(
                p-> {
                    Double precioTotal = p.getPrecio() * 1.50d; //Para evitar problemas de mutabilidad de lista de nuestros productos

                    Productos newProductos =  (Productos) p.clone(); //cast porque devuelve un Object Generico.
                    newProductos.setPrecio(precioTotal.intValue());
                    return newProductos;
                }
        ).collect(Collectors.toList());

        //return repositorio.findAll(); /** COMPLEJIDAD 0, pero añadimos con un plusvalia**/
    }

    @Override
    public Productos buscaId(Long idProducto){
        return this.repositorio.buscaId((long) idProducto);
    }

}
