package com.sippsaa.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sippsaa.dtos.LoginRequest;
import com.sippsaa.dtos.LoginResponse;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/api/auth")
@Tag(name = "Autentication controller", description = "Endpoints para el logeo usuarios.")
public class AutenticacionController {
	
	@Autowired
	private AuthenticationManager authenticationManager;
	
	@Operation(
	        summary = "Logea en el sistema.",
	        description = "Logea el usuario en el sistema. Requiere tener un usuario en el sistema."
	        )
	@PostMapping("/login")
	public ResponseEntity<?> login(@RequestBody LoginRequest loginRequest) {
		try {
			Authentication authentication = authenticationManager.authenticate(
					new UsernamePasswordAuthenticationToken(
						loginRequest.usuario(),
						loginRequest.password()
					)
				);
				
				return ResponseEntity.ok(new LoginResponse("Inicio de sesion exitoso", loginRequest.usuario()));
		} catch (Exception e) {
			return ResponseEntity.status(401).body("Credenciales inválidas");
		}
	}
}
