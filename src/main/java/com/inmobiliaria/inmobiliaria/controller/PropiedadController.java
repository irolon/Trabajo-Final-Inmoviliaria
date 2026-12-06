package com.inmobiliaria.inmobiliaria.controller;

import com.inmobiliaria.inmobiliaria.model.Consulta;
import com.inmobiliaria.inmobiliaria.model.Operacion;
import com.inmobiliaria.inmobiliaria.model.Propiedad;
import com.inmobiliaria.inmobiliaria.model.TipoPropiedad;
import com.inmobiliaria.inmobiliaria.service.PropiedadService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
public class PropiedadController {

    @Autowired
    private PropiedadService propiedadService;

    @GetMapping("/")
    public String inicio(Model model) {
        model.addAttribute("propiedades", propiedadService.listarDestacadas());
        return "inicio";
    }

    @GetMapping("/propiedades")
    public String catalogo(@RequestParam(required = false) Operacion operacion,
                           @RequestParam(required = false) TipoPropiedad tipo,
                           @RequestParam(defaultValue = "0") int page,
                           Model model) {

        // Muestra la primera pagina si es invalida
        if (page < 0 || page > 1000) {
            page = 0;
        }

        List<Propiedad> propiedades = propiedadService.listarDisponibles(operacion, tipo, page);
        List<Propiedad> siguientes = propiedadService.listarDisponibles(operacion, tipo, page + 1);

        model.addAttribute("propiedades", propiedades);
        model.addAttribute("page", page);
        model.addAttribute("haySiguiente", !siguientes.isEmpty());


        // Para que los filtros se mantengan
        model.addAttribute("operacion", operacion);
        model.addAttribute("tipo", tipo);
        return "propiedades";
    }

    @GetMapping("/propiedades/{id}")
    public String ficha(@PathVariable Long id, Model model) {
        Propiedad propiedad = propiedadService.buscarPorId(id);

        if (propiedad == null || !propiedad.isDisponible()) {
            return "redirect:/propiedades";
        }

        model.addAttribute("propiedad", propiedad);

        // Para el formulario de consulta
        model.addAttribute("consulta", new Consulta());
        return "propiedad";
    }
}