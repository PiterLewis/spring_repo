package com.hibernate2.repositorios;

import com.hibernate2.entidades.Persona;
import org.springframework.data.repository.CrudRepository;

//repositorio DAO, data access object Persona(objetoatratar), Long(tipo de la clave primaria).
// **CRUD -> create, read, update, delete Operations**
public interface RepositorioPersona extends CrudRepository<Persona, Long> {


}
