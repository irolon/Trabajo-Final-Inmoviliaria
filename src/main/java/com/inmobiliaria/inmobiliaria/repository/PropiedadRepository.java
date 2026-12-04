package com.inmobiliaria.inmobiliaria.repository;

import com.inmobiliaria.inmobiliaria.model.Operacion;
import com.inmobiliaria.inmobiliaria.model.Propiedad;
import com.inmobiliaria.inmobiliaria.model.TipoPropiedad;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PropiedadRepository extends JpaRepository<Propiedad, Long> {

    List<Propiedad> findByDisponibleTrue(Pageable pageable);

    List<Propiedad> findTop3ByDisponibleTrueOrderByIdDesc();

    List<Propiedad> findByDisponibleTrueAndOperacion(Operacion operacion, Pageable pageable);

    List<Propiedad> findByDisponibleTrueAndTipo(TipoPropiedad tipo, Pageable pageable);

    List<Propiedad> findByDisponibleTrueAndOperacionAndTipo(Operacion operacion, TipoPropiedad tipo, Pageable pageable);
}