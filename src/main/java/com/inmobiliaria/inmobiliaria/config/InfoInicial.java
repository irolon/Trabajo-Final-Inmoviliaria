package com.inmobiliaria.inmobiliaria.config;

import com.inmobiliaria.inmobiliaria.model.Rol;
import com.inmobiliaria.inmobiliaria.model.Usuario;
import com.inmobiliaria.inmobiliaria.repository.UsuarioRepository;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class InfoInicial {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @PostConstruct
    public void cargarUsuarios() {
        crearUsuario("admin", "CLAVE_ADMIN", Rol.ADMIN);
        crearUsuario("agente", "CLAVE_AGENTE", Rol.AGENTE);
        crearUsuario("cliente", "CLAVE_CLIENTE", Rol.CLIENTE);
    }
s
    // Crea el usuario solo si todavía no existe
    private void crearUsuario(String username, String password, Rol rol) {
        if (usuarioRepository.findByUsername(username) == null) {
            Usuario usuario = new Usuario(username, passwordEncoder.encode(password), rol);
            usuarioRepository.save(usuario);
        }
    }
}