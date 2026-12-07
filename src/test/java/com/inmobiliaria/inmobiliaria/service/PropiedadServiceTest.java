package com.inmobiliaria.inmobiliaria.service;

import com.inmobiliaria.inmobiliaria.repository.ConsultaRepository;
import com.inmobiliaria.inmobiliaria.repository.PropiedadRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

// Los repositorios son de mentira (mocks), así el test no usa la base de datos
@ExtendWith(MockitoExtension.class)
class PropiedadServiceTest {

    @Mock
    private PropiedadRepository propiedadRepository;

    @Mock
    private ConsultaRepository consultaRepository;

    @InjectMocks
    private PropiedadService propiedadService;

    @Test
    void noEliminaUnaPropiedadConConsultas() {
        when(consultaRepository.existsByPropiedadId(1L)).thenReturn(true);

        boolean eliminada = propiedadService.eliminar(1L);

        assertFalse(eliminada);
        verify(propiedadRepository, never()).deleteById(1L);
    }

    @Test
    void eliminaUnaPropiedadSinConsultas() {
        when(consultaRepository.existsByPropiedadId(1L)).thenReturn(false);

        boolean eliminada = propiedadService.eliminar(1L);

        assertTrue(eliminada);
        verify(propiedadRepository).deleteById(1L);
    }
}