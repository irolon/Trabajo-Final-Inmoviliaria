package com.inmobiliaria.inmobiliaria.repository;

import com.inmobiliaria.inmobiliaria.model.Propiedad;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PropiedadRepository extends JpaRepository<Propiedad, Long> {

    List<Propiedad> findByDisponibleTrue();

    List<Propiedad> findTop3ByDisponibleTrueOrderByIdDesc();
}