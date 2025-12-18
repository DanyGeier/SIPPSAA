package com.sippsaa.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "persona")
@Data
public class Persona {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idPersona;

    @Column(name = "nombre", nullable = false, length = 45)
    private String nombre;

    @Column(name = "apellido", nullable = false, length = 45)
    private String apellido;

    @Column(name = "legajo", nullable = false, length = 45, unique = true)
    private String legajo;

    @Column(name = "num_doc", nullable = false, length = 45)
    private String numDoc;

    @Column(name = "tipo_doc", nullable = false, length = 45)
    private String tipoDoc;

    @Column(name = "antiguedad_unla", nullable = false)
    private int antiguedadUnla;

    @Column(name = "antiguedad", nullable = false)
    private int antiguedad;

    @Column(name = "estado", nullable = false)
    private boolean estado;

    @Column(name = "titulo", nullable = false)
    private int titulo;

    @Column(name = "id_usuario", nullable = false)
    private Long idUsuario;

    @Column(name = "id_cargo_persona", nullable = false)
    private Long idCargoPersona;


}
