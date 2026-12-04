package com.inmobiliaria.inmobiliaria.repository;

import com.inmobiliaria.inmobiliaria.model.Consulta;
import com.inmobiliaria.inmobiliaria.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ConsultaRepository extends JpaRepository<Consulta, Long> {

    List<Consulta> findByUsuario(Usuario usuario);

    boolean existsByPropiedadId(Long id);
}
