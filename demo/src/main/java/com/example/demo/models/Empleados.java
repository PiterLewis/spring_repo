package com.example.demo.models;

public class Empleados {

    private String nombre;
    private String apellido;
    private String puesto;
    private String direccion;
    private Integer edad;
    private Integer telefono;
    private Integer id;

    public Empleados(String nombre, String apellido, String puesto,String direccion, Integer edad, Integer telefono, Integer id){
        this.nombre = nombre;
        this.apellido = apellido;
        this.puesto = puesto;
        this.direccion = direccion;
        this.edad = edad;
        this.telefono = telefono;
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

    public String getPuesto() {
        return puesto;
    }

    public void setPuesto(String puesto) {
        this.puesto = puesto;
    }

    public Integer getEdad() {
        return edad;
    }

    public void setEdad(Integer edad) {
        this.edad = edad;
    }

    public Integer getTelefono() {
        return telefono;
    }

    public void setTelefono(Integer telefono) {
        this.telefono = telefono;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }
}
