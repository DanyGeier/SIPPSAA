package com.sippsaa.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.sippsaa.entities.Rol;

@Repository
public interface RolRepository extends JpaRepository<Rol, Long>{

    Optional<Rol> findByNombreRol(String nombre);


}