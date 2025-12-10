package com.sippsaa.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.sippsaa.entities.Persona;

@Repository
public interface PersonaRepository extends JpaRepository<Persona, Long>{

    Optional<Persona> findByNombreAndApellido(String nombre, String apellido);

    Optional<Persona> findByLegajo(String legajo);

}
