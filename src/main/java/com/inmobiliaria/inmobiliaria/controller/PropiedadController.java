package com.inmobiliaria.inmobiliaria.controller;

import com.inmobiliaria.inmobiliaria.model.Propiedad;
import com.inmobiliaria.inmobiliaria.service.PropiedadService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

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
    public String catalogo(Model model) {
        model.addAttribute("propiedades", propiedadService.listarDisponibles());
        return "propiedades";
    }


    @GetMapping("/propiedades/{id}")
    public String ficha(@PathVariable Long id, Model model) {
        Propiedad propiedad = propiedadService.buscarPorId(id);

        if (propiedad == null || !propiedad.isDisponible()) {
            return "redirect:/propiedades";
        }

        model.addAttribute("propiedad", propiedad);
        return "propiedad";
    }
}