# Urbana — Sistema de gestión inmobiliaria

Aplicación web para una inmobiliaria hecha con Spring Boot. Trabajo final integrador de **Programación Avanzada** y **Producción Web** (Escuela Da Vinci).

## Funcionalidades
- Catálogo público de propiedades con filtros por operación y tipo, y paginación.
- ABM de propiedades con foto (agentes y administrador).
- Login con roles **ADMIN**, **AGENTE** y **CLIENTE**. Las contraseñas se guardan con BCrypt.
- Registro de clientes y consultas por propiedad.
- Gestión de consultas: marcar como respondida y eliminar.
- ABM de usuarios con activar y desactivar (administrador).
- Páginas de Quiénes somos y Contacto.

## Tecnologías
- Java 17 · Spring Boot 4.2 · Maven
- Spring Data JPA (Hibernate) · MySQL
- Spring Security (BCrypt) · Thymeleaf · HTML y CSS
- JUnit 5 y Mockito, con H2 en memoria para los tests

## Cómo correrlo
1. Iniciar MySQL en XAMPP (puerto 3306, usuario `root` sin contraseña).
2. Importar `inmobiliaria_final.sql`, que está en la raíz del proyecto, desde phpMyAdmin → Importar. Crea la base `inmobiliaria_final` con datos de prueba.
3. En la carpeta del proyecto, ejecutar:
   ```
   .\mvnw spring-boot:run
   ```
4. Abrir http://localhost:8080

Si MySQL usa otro usuario o contraseña, cambiarlos en `src/main/resources/application.properties`.

## Usuarios de prueba
| Usuario | Rol |
|---|---|
| admin | ADMIN |
| agente | AGENTE |
| cliente | CLIENTE |

Las contraseñas están en `src/main/java/com/inmobiliaria/inmobiliaria/config/InfoInicial.java`. Esa clase crea estos usuarios al arrancar si todavía no existen.

## Tests
```
.\mvnw test
```
Usan una base H2 en memoria. Hay un test que comprueba que la aplicación arranca y dos tests unitarios del service de propiedades, hechos con Mockito: una propiedad con consultas no se puede eliminar y una sin consultas sí.