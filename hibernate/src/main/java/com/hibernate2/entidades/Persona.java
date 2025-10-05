package com.hibernate2.entidades;

import jakarta.persistence.*;

@Entity
@Table(name = "personas") //mapeo a tabla "personas"
public class Persona {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    //@Column(name = "nombres") //mapeo si los atributos tienen distinto nombre//a las columnas de las tablas
    private String nombre;


    private String apellido;
    private String lenguaje;

    public Persona(){} //constructor exclusivo para hibernate y jpa

    public Persona(Long id, String nombre
            , String apellido, String lenguaje){
        this.id=id;
        this.nombre = nombre;
        this.apellido = apellido;
        this.lenguaje = lenguaje;
    }
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getLenguaje() {
        return lenguaje;
    }

    public void setLenguaje(String lenguaje) {
        this.lenguaje = lenguaje;
    }

    @Override
    public String toString() {
        return "Persona{" +
                "id=" + id +
                ", nombre='" + nombre + '\'' +
                ", apellido='" + apellido + '\'' +
                ", lenguaje='" + lenguaje + '\'' +
                '}';
    }
}
