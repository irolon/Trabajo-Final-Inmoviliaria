package com.inmobiliaria.inmobiliaria.repository;

import com.inmobiliaria.inmobiliaria.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

    Usuario findByUsername(String username);

}