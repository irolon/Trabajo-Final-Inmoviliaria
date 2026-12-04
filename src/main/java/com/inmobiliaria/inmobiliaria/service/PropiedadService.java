package com.inmobiliaria.inmobiliaria.service;

import com.inmobiliaria.inmobiliaria.model.Propiedad;
import com.inmobiliaria.inmobiliaria.repository.ConsultaRepository;
import com.inmobiliaria.inmobiliaria.repository.PropiedadRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PropiedadService {

    @Autowired
    private PropiedadRepository propiedadRepository;

    @Autowired
    private ConsultaRepository consultaRepository;

    public List<Propiedad> listarTodas() {
        return propiedadRepository.findAll();
    }

    public List<Propiedad> listarDisponibles() {
        return propiedadRepository.findByDisponibleTrue();
    }

    public List<Propiedad> listarDestacadas() {
        return propiedadRepository.findTop3ByDisponibleTrueOrderByIdDesc();
    }

    public Propiedad buscarPorId(Long id) {
        return propiedadRepository.findById(id).orElse(null);
    }

    public void guardar(Propiedad propiedad) {
        propiedadRepository.save(propiedad);
    }

    public boolean eliminar(Long id) {
        if (consultaRepository.existsByPropiedadId(id)) {
            return false;
        }
        propiedadRepository.deleteById(id);
        return true;
    }
}