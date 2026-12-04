package com.inmobiliaria.inmobiliaria.service;

import com.inmobiliaria.inmobiliaria.model.Operacion;
import com.inmobiliaria.inmobiliaria.model.Propiedad;
import com.inmobiliaria.inmobiliaria.model.TipoPropiedad;
import com.inmobiliaria.inmobiliaria.repository.ConsultaRepository;
import com.inmobiliaria.inmobiliaria.repository.PropiedadRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PropiedadService {

    @Autowired
    private PropiedadRepository propiedadRepository;

    @Autowired
    private ConsultaRepository consultaRepository;

    public List<Propiedad> listarTodas(int page) {
        Pageable pageable = PageRequest.of(page, 10, Sort.by("id").descending());
        return propiedadRepository.findAll(pageable).getContent();
    }

    // Para el catálogo, 6 por página. Los filtros que vienen en null no se usan
    public List<Propiedad> listarDisponibles(Operacion operacion, TipoPropiedad tipo, int page) {
        Pageable pageable = PageRequest.of(page, 6, Sort.by("id").descending());

        if (operacion != null && tipo != null) {
            return propiedadRepository.findByDisponibleTrueAndOperacionAndTipo(operacion, tipo, pageable);
        }
        if (operacion != null) {
            return propiedadRepository.findByDisponibleTrueAndOperacion(operacion, pageable);
        }
        if (tipo != null) {
            return propiedadRepository.findByDisponibleTrueAndTipo(tipo, pageable);
        }
        return propiedadRepository.findByDisponibleTrue(pageable);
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