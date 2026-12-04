package com.inmobiliaria.inmobiliaria.controller;

import com.inmobiliaria.inmobiliaria.model.Propiedad;
import com.inmobiliaria.inmobiliaria.service.PropiedadService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/gestion/propiedades")
public class GestionPropiedadController {

    @Autowired
    private PropiedadService propiedadService;

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("propiedades", propiedadService.listarTodas());
        return "gestion/propiedades";
    }

    @GetMapping("/nueva")
    public String nueva(Model model) {
        model.addAttribute("propiedad", new Propiedad());
        return "gestion/propiedad-formulario";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Long id, Model model) {
        Propiedad propiedad = propiedadService.buscarPorId(id);

        if (propiedad == null) {
            return "redirect:/gestion/propiedades";
        }

        model.addAttribute("propiedad", propiedad);
        return "gestion/propiedad-formulario";
    }

    @PostMapping("/guardar")
    public String guardar(@Valid @ModelAttribute("propiedad") Propiedad propiedad, BindingResult resultado) {
        if (resultado.hasErrors()) {
            return "gestion/propiedad-formulario";
        }

        propiedadService.guardar(propiedad);
        return "redirect:/gestion/propiedades";
    }

    @PostMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id, RedirectAttributes redirect) {
        if (!propiedadService.eliminar(id)) {
            redirect.addFlashAttribute("error", "No se puede eliminar la propiedad porque tiene consultas");
        }
        return "redirect:/gestion/propiedades";
    }
}