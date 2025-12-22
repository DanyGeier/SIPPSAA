package com.sippsaa.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sippsaa.entities.Usuario;
import com.sippsaa.service.UsuarioService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/api/usuarios")
@Tag(name = "ABM de Usuario", description = "Endpoints para administrar usuarios.")
public class UsuarioController {
	
	@Autowired
	private UsuarioService usuarioService;
	
	@Operation(
	        summary = "Crear un nuevo usuario (Admin)",
	        description = "Crea un nuevo usuario en el sistema. Requiere rol de Administrador."
	        )
	@PreAuthorize("hasRole('ADMIN')")
	@PostMapping
	public ResponseEntity<Usuario> crearUsuario(@RequestBody Usuario usuario){
		try {
			Usuario nuevoUsuario = usuarioService.crearUsuario(usuario);
			return new ResponseEntity<>(nuevoUsuario, HttpStatus.CREATED);
		} catch (IllegalArgumentException e) {
			return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
		}
	}
	
	@Operation(
	        summary = "Modifica un usuario",
	        description = "Modifica un usuario en el sistema."
	        )
	@PutMapping("/{id}")
	public ResponseEntity<Usuario> actualizarUsuario(@PathVariable Long id, @RequestBody Usuario usuarioDetalles){
		try {
			Usuario usuarioActualizado = usuarioService.actualizarUsuario(id, usuarioDetalles);
			return new ResponseEntity<>(usuarioActualizado, HttpStatus.OK);
		} catch (RuntimeException e) {
			return new ResponseEntity<>(HttpStatus.NOT_FOUND);
		}
	}
	
	@Operation(
	        summary = "Elimina un usuario",
	        description = "Elimina un usuario en el sistema (baja fisica)."
	        )
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> eliminarUsuario(@PathVariable Long id){
		try {
			usuarioService.eliminarUsuario(id);
			return new ResponseEntity<>(HttpStatus.NO_CONTENT);
		} catch (RuntimeException e) {
			return new ResponseEntity<>(HttpStatus.NOT_FOUND);
		}
	}
}
