package com.sippsaa.dtos;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;

public record UsuarioRequest(

        @NotEmpty(message = "El nombre no puede estar vacío")
        String nombre,

        @NotEmpty(message = "El apellido no puede estar vacío")
        String apellido,

        @NotEmpty(message = "El nombre de usuario no puede estar vacío")
        @Size(min = 4, message = "El nombre de usuario debe tener al menos 4 caracteres")
        String usuario,

        @NotEmpty(message = "La contraseña no puede estar vacía")
        @Size(min = 6, message = "La contraseña debe tener al menos 6 caracteres")
        String password,

        @NotEmpty(message = "El tipo no puede estar vacío")
        String tipo,

        @NotEmpty(message = "El departamento no puede estar vacío")
        Integer departamento,

        @NotEmpty(message = "La direccion no puede estar vacío")
        Integer direccion,

        @NotEmpty(message = "Se debe especificar un ID de rol")
        Long rolId
) {}