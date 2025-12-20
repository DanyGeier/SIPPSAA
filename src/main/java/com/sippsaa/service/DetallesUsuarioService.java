package com.sippsaa.service;

import java.util.Collections;

import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.sippsaa.entities.Usuario;
import com.sippsaa.repository.UsuarioRepository;

@Service
public class DetallesUsuarioService implements UserDetailsService {
	
	private final UsuarioRepository usuarioRepository;

	public DetallesUsuarioService(UsuarioRepository usuarioRepository) {
		this.usuarioRepository = usuarioRepository;
	}
	
	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		Usuario usuarioEncontrado = usuarioRepository.findByUsuario(username)
				.orElseThrow(()-> new UsernameNotFoundException("Usuario no encontrado: " + username));
		
		return new User(
			usuarioEncontrado.getUsuario(),
			usuarioEncontrado.getPassword(),
			Collections.singletonList(new SimpleGrantedAuthority("ROLE_" + usuarioEncontrado.getTipo().toUpperCase()))
		);
	}
}
