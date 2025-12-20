package com.sippsaa.service;
import com.sippsaa.entities.Rol;
import com.sippsaa.repository.RolRepository;

import org.springframework.beans.factory.annotation.Autowired;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

@Service
public class RolService{

    @Autowired
    private RolRepository rolRepository;

    private List<Rol> traerTodos(){
        return rolRepository.findAll();
    }

    public Optional<Rol> traerPorId(Long idRol) {
        return rolRepository.findById(idRol);
    }

    public Optional<Rol> traerPorNombreRol(String nombreRol) {
        return rolRepository.findByNombreRol(nombreRol);
    }

}