# SIPPSAA

- Proyecto de migración SIPPSAA - Universidad Nacional de Lanús.
- Sistema desarrollado con Spring Boot para la gestión presupuestaria y administrativa.

## Tecnologías
- Java 17+
- Spring Boot
- Hibernate (JPA)
- PostgreSQL 16
- Maven
- Swagger 

## Requisitos previos
- Java JDK 17 instalado
- PostgreSQL 16 con la base de datos creada
- Cliente HTTP instalado (Postman)

## Estructura del repositorio
- src/main/java: controladores, servicios, repositorios, entidades, dtos
- src/main/resources/application.properties: configuración de variables de entorno

## Base de datos
- Schema esperado: SIPPSAA (si fue creado con comillas en PostgreSQL es case-sensitive).
- Inserciones mínimas de ejemplo (usar hashed password):

```
INSERT INTO "sippsaa".rol (id_rol, nombre_rol) VALUES (1, 'ADMIN');
INSERT INTO "sippsaa".usuario (id_usuario, nombre, apellido, usuario, password, tipo, departamento, direccion, id_rol) 
VALUES (1, 'Franco', 'Romay', 'fromay', '$2a$10$mZu6vfvteMNyVmJ0XboI9OB9Ne1nsP9nOW85xpLAcaKhzgGjKoM0O', 'admin', 1, 1, 1);
```

Notas:
- La fila en rol debe existir antes de insertar usuario (FK id_rol).
- Asegurar de usar el mismo algoritmo de hashing que la aplicación.

## Ejecutar la aplicación
- Desde IDE: configurar Run Configuration y añadir variables de entorno.

## Configuración (variables de entorno)
El proyecto usa placeholders en application.properties.

Ejemplo en src/main/resources/application.properties:

```
spring.datasource.url=${SPRING_DATASOURCE_URL:urlDeLaBD} (ej: jdbc:postgresql://localhost:5432/SIPPSAA)
spring.datasource.username=${SPRING_DATASOURCE_USERNAME:usuarioDePG}
spring.datasource.password=${SPRING_DATASOURCE_PASSWORD:contraseñaDePG}
```

Formas de proporcionar valores de entorno:
- Eclipse (Run Configurations → Environment): agregar SPRING_DATASOURCE_URL, SPRING_DATASOURCE_USERNAME, SPRING_DATASOURCE_PASSWORD
- IntelliJ (Edit Configurations → Environment variables)

## Endpoints principales
- POST /api/auth/login — Autenticación (body: usuario, password)
- ABM usuarios: rutas bajo /api/usuarios (revisar UsuarioController)
- Otros recursos: programas, subprogramas, proyectos, obras, actividades (ver controladores en src/main/java/com/sippsaa/controllers)

Ejemplo de login (curl):

```
curl -X POST http://localhost:8080/api/auth/login \
 -H "Content-Type: application/json" \
 -d '{"usuario":"fromay","password":"admin"}'
```

Ejemplo de petición para crear usuario (Postman body JSON):

```
{
  "nombre": "Franco",
  "apellido": "Romay",
  "usuario": "fromay",
  "password": "admin",
  "tipo": "admin",
  "idRol": 1
}
```

## Documentación API (Swagger)
- Configuración incluida via OpenApiConfig.java
- URLs habituales tras arrancar la app:
  - http://localhost:8080/swagger-ui/index.html

## Pruebas con Postman
1) Login: POST /api/auth/login con JSON { "usuario": "fromay", "password": "admin" }
2) Probar ABM usuarios en /api/usuarios.

