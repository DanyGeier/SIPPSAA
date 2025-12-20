package com.sippsaa.dtos;
import jakarta.validation.constraints.NotEmpty;

public record LoginRequest(
   @NotEmpty(message = "El usuario no puede estar vacio")
   String usuario,
   @NotEmpty(message = "La contraseña no puede estar vacia")
   String password
) {}