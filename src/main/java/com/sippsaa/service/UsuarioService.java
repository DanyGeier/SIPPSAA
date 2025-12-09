package com.sippsaa.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.sippsaa.entities.Usuario;
import com.sippsaa.repository.UsuarioRepository;

@Service
public class UsuarioService {

	@Autowired
	private UsuarioRepository usuarioRepository;
	
	@Autowired
	private PasswordEncoder passwordEncoder;
	
	//Crear usuario
	public Usuario crearUsuario(Usuario nuevoUsuario) {
		if (usuarioRepository.findByUsername(nuevoUsuario.getUsuario()).isPresent()){
			throw new IllegalArgumentException("El nombre de usuario ya esta en uso.");
		}
		
		//Cifrado de contraseña
		String passwordCifrada = passwordEncoder.encode(nuevoUsuario.getPassword());
		nuevoUsuario.setPassword(passwordCifrada);
	
		return usuarioRepository.save(nuevoUsuario);
	}
	
	//Eliminar usuario
	public void eliminarUsuario(Long id) {
		if (!usuarioRepository.existsById(id)) {
			throw new RuntimeException("Usuario no encontrado con ID: " + id);
		}
		usuarioRepository.deleteById(id);
	}
	
	//Modificacion usuario
	public Usuario actualizarUsuario(Long id, Usuario usuarioDetalles) {
		Optional<Usuario> usuarioExistente = usuarioRepository.findById(id);
		
		if (usuarioExistente.isPresent()) {
			Usuario usuario = usuarioExistente.get();
			
			//Campos
			usuario.setNombre(usuarioDetalles.getNombre());
			usuario.setApellido(usuarioDetalles.getApellido());
			usuario.setUsuario(usuarioDetalles.getUsuario());
			usuario.setTipo(usuarioDetalles.getTipo());   //Actualizacion de ROL!
			
			//Solo actualizar password si es necesario y encriptarla
			//usuario.setPassword(passwordEncoder.encode(usuarioDetalles.getPassword()));
			
			return usuarioRepository.save(usuario);
		} else {
			throw new RuntimeException("Usuario no encontrado con ID: "+ id);
		}
	}
}
