package com.sippsaa.entities;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "usuario")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Usuario {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long idUsuario;

	@Column(name = "nombre", nullable = false, length = 45)
	private String nombre;
	
	@Column(name = "apellido", nullable = false, length = 45)
	private String apellido;
	
	@Column(name = "usuario", nullable = false, length = 45, unique = true)
	private String usuario;
	
	@Column(name = "password", nullable = false, length = 255)
	private String password;
	
	@Column(name = "tipo", nullable = false, length = 45)
	private String tipo;
	
	@Column(name = "departamento", nullable = false)
	private Integer departamento;
	
	@Column(name = "direccion", nullable = false)
	private Integer direccion;

    @ManyToOne
    @JoinColumn(name = "id_rol", nullable = true)
    private Rol idRol;
	
}
