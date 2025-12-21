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

@RestController
@RequestMapping("/api/usuarios")
public class UsuarioController {
	
	@Autowired
	private UsuarioService usuarioService;
	
	//POST /api/usuarios
	@PreAuthorize("hasRole('ADMIN')")
	@PostMapping
	public ResponseEntity<Usuario> crearUsuario(@RequestBody Usuario usuario){
		try {
			Usuario nuevoUsuario = usuarioService.crearUsuario(usuario);
			//Se retorna el usuario creado con el estado HTTP 201 (Created)
			return new ResponseEntity<>(nuevoUsuario, HttpStatus.CREATED);
		} catch (IllegalArgumentException e) {
			//Retorna el error con el estado 404 (Bad request)
			return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
		}
	}
	
	//PUT /api/usuarios/{id}
	@PutMapping("/{id}")
	public ResponseEntity<Usuario> actualizarUsuario(@PathVariable Long id, @RequestBody Usuario usuarioDetalles){
		try {
			Usuario usuarioActualizado = usuarioService.actualizarUsuario(id, usuarioDetalles);
			//HTTP 200 OK
			return new ResponseEntity<>(usuarioActualizado, HttpStatus.OK);
		} catch (RuntimeException e) {
			//Si el services lanza una excepcion, ejemplo usuario no encontrado
			//HTTP 404 NOT FOUND
			return new ResponseEntity<>(HttpStatus.NOT_FOUND);
		}
	}
	
	//DELETE /api/usuarios/{id}
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> eliminarUsuario(@PathVariable Long id){
		try {
			usuarioService.eliminarUsuario(id);
			//HTTP 204 NO CONTENT
			return new ResponseEntity<>(HttpStatus.NO_CONTENT);
		} catch (RuntimeException e) {
			//Lanza una excepcion el service si por ejemplo usuario no encontrado
			//HTTP 404 NOT FOUND
			return new ResponseEntity<>(HttpStatus.NOT_FOUND);
		}
	}
}
