package com.inmobiliaria.inmobiliaria.service;

import com.inmobiliaria.inmobiliaria.model.Consulta;
import com.inmobiliaria.inmobiliaria.model.Usuario;
import com.inmobiliaria.inmobiliaria.repository.ConsultaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ConsultaService {

    @Autowired
    private ConsultaRepository consultaRepository;

    public void guardar(Consulta consulta) {
        consultaRepository.save(consulta);
    }

    public List<Consulta> listarTodas() {
        return consultaRepository.findAll(Sort.by("fecha").descending());
    }

    public List<Consulta> listarPorUsuario(Usuario usuario) {
        return consultaRepository.findByUsuario(usuario);
    }

    public Consulta buscarPorId(Long id) {
        return consultaRepository.findById(id).orElse(null);
    }

    public void marcarRespondida(Consulta consulta) {
        consulta.setRespondida(true);
        consultaRepository.save(consulta);
    }

    public void eliminar(Long id) {
        consultaRepository.deleteById(id);
    }
}