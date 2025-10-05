package com.hibernate2;

import com.hibernate2.entidades.Persona;
import com.hibernate2.repositorios.RepositorioPersona;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.List;

@SpringBootApplication
public class Hibernate2Application implements CommandLineRunner {

    @Autowired
    private RepositorioPersona repositorio; //objeto para inyeccion de dependencia

    public static void main(String[] args) {
        SpringApplication.run(Hibernate2Application.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        //para admitir parámetros
        List<Persona> personas = (List<Persona>) repositorio.findAll();
        personas.stream().forEach(persona -> System.out.println(persona));

        //

    }
}
