package com.inmobiliaria.inmobiliaria.service;

import com.inmobiliaria.inmobiliaria.model.Rol;
import com.inmobiliaria.inmobiliaria.model.Usuario;
import com.inmobiliaria.inmobiliaria.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UsuarioService implements UserDetailsService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    // Este metodo se utiliza cuando alguien intenta iniciar sesion
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Usuario usuario = usuarioRepository.findByUsername(username);

        if (usuario == null) {
            throw new UsernameNotFoundException("No existe el usuario: " + username);
        }

        return User.builder()
                .username(usuario.getUsername())
                .password(usuario.getPassword())
                .roles(usuario.getRol().name())
                .disabled(!usuario.isActivo())
                .build();
    }

    public Usuario buscarPorUsername(String username) {
        return usuarioRepository.findByUsername(username);
    }

    public void registrarCliente(String username, String password) {
        Usuario usuario = new Usuario(username, passwordEncoder.encode(password), Rol.CLIENTE);
        usuarioRepository.save(usuario);
    }

    public List<Usuario> listarTodos() {
        return usuarioRepository.findAll();
    }

    public Usuario buscarPorId(Long id) {
        return usuarioRepository.findById(id).orElse(null);
    }

    // El admin crea un usuario con cualquier rol
    public void crearUsuario(String username, String password, Rol rol) {
        Usuario usuario = new Usuario(username, passwordEncoder.encode(password), rol);
        usuarioRepository.save(usuario);
    }

    public void editarUsuario(Usuario usuario, String username, String password, Rol rol) {
        usuario.setUsername(username);
        usuario.setRol(rol);

        if (!password.isBlank()) {
            usuario.setPassword(passwordEncoder.encode(password));
        }

        usuarioRepository.save(usuario);
    }

    public void cambiarEstado(Usuario usuario) {
        usuario.setActivo(!usuario.isActivo());
        usuarioRepository.save(usuario);
    }
}