package com.sippsaa.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.sippsaa.entities.Persona;
import com.sippsaa.repository.PersonaRepository;

@Service
public class PersonaService {

    @Autowired
    private PersonaRepository personaRepository;

    // Crear persona
    public Persona crearPersona(Persona nuevaPersona) {
        if (personaRepository.findByLegajo(nuevaPersona.getLegajo()).isPresent()){
            throw new IllegalArgumentException("El legajo ya esta en uso.");
        }

        return personaRepository.save(nuevaPersona);
    }

    // Eliminar persona
    public void eliminarPersona(Long id) {
        if (!personaRepository.existsById(id)) {
            throw new RuntimeException("Persona no encontrada con ID: " + id);
        }
        personaRepository.deleteById(id);
    }

    // Modificacion persona
    public Persona actualizarPersona(Long id, Persona personaDetalles) {
        Optional<Persona> personaExistente = personaRepository.findById(id);

        if (personaExistente.isPresent()) {
            Persona persona = personaExistente.get();

            // Campos
            persona.setNombre(personaDetalles.getNombre());
            persona.setApellido(personaDetalles.getApellido());
            persona.setLegajo(personaDetalles.getLegajo());
            persona.setNumDoc(personaDetalles.getNumDoc());
            persona.setTipoDoc(personaDetalles.getTipoDoc());
            persona.setAntiguedadUnla(personaDetalles.getAntiguedadUnla());
            persona.setAntiguedad(personaDetalles.getAntiguedad());
            persona.setEstado(personaDetalles.isEstado());
            persona.setTitulo(personaDetalles.getTitulo());
            persona.setIdUsuario(personaDetalles.getIdUsuario());
            persona.setIdCargoPersona(personaDetalles.getIdCargoPersona());

            return personaRepository.save(persona);
        } else {
            throw new RuntimeException("Persona no encontrada con ID: " + id);
        }
    }
}

