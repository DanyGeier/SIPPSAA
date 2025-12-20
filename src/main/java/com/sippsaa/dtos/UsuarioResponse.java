package com.sippsaa.dtos;

public record UsuarioResponse(
        Long idUsuario,
        String nombre,
        String apellido,
        String usuario,
        String password,
        String tipo,
        Integer departamento,
        Integer direccion,
        Long idRol
) {}