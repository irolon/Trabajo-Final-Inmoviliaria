package com.inmobiliaria.inmobiliaria.controller;

import com.inmobiliaria.inmobiliaria.model.Propiedad;
import com.inmobiliaria.inmobiliaria.service.PropiedadService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/gestion/propiedades")
public class GestionPropiedadController {

    @Autowired
    private PropiedadService propiedadService;

    @GetMapping
    public String listar(@RequestParam(defaultValue = "0") int page, Model model) {

        // Si la pagina no es válida muestra la primera
        if (page < 0 || page > 1000) {
            page = 0;
        }

        List<Propiedad> propiedades = propiedadService.listarTodas(page);
        List<Propiedad> siguientes = propiedadService.listarTodas(page + 1);

        model.addAttribute("propiedades", propiedades);
        model.addAttribute("page", page);
        model.addAttribute("haySiguiente", !siguientes.isEmpty());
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
    public String guardar(@Valid @ModelAttribute("propiedad") Propiedad propiedad, BindingResult resultado, Model model) {
        if (resultado.hasErrors()) {
            List<String> errores = new ArrayList<>();

            for (FieldError error : resultado.getFieldErrors()) {
                String campo = error.getField();

                // Valida si el dato no se pudo convertir
                if (!error.isBindingFailure()) {
                    errores.add(error.getDefaultMessage());
                } else if (campo.equals("precio")) {
                    errores.add("El precio tiene que ser un numero");
                } else if (campo.equals("ambientes")) {
                    errores.add("Los ambientes tienen que ser un numero entero");
                } else if (campo.equals("metrosCuadrados")) {
                    errores.add("Los metros cuadrados tienen que ser un número entero");
                } else {
                    errores.add("El dato ingresado en " + campo + " no es valido");
                }
            }

            model.addAttribute("errores", errores);
            return "gestion/propiedad-formulario";
        }

        // Valida que el ID existas
        if (propiedad.getId() != null && propiedadService.buscarPorId(propiedad.getId()) == null) {
            return "redirect:/gestion/propiedades";
        }

        // Saca los espacios de más
        propiedad.setDireccion(propiedad.getDireccion().trim());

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