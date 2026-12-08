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
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/gestion/propiedades")
public class GestionPropiedadController {

    @Autowired
    private PropiedadService propiedadService;

    @GetMapping
    public String listar(@RequestParam(defaultValue = "0") int page, Model model) {

        // Si la pagina no es valida muestra la primera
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
    public String guardar(@Valid @ModelAttribute("propiedad") Propiedad propiedad, BindingResult resultado,
                          @RequestParam(required = false) MultipartFile archivo, Model model) throws IOException {
        List<String> errores = new ArrayList<>();

        if (resultado.hasErrors()) {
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
        }

        if (archivo != null && !archivo.isEmpty()) {
            String tipo = archivo.getContentType();

            if (!"image/jpeg".equals(tipo) && !"image/png".equals(tipo)) {
                errores.add("La foto tiene que ser JPG o PNG");
            } else if (archivo.getSize() > 5 * 1024 * 1024) {
                errores.add("La foto no puede pesar más de 5 MB");
            }
        }

        if (!errores.isEmpty()) {
            model.addAttribute("errores", errores);
            return "gestion/propiedad-formulario";
        }

        propiedad.setFoto(null);

        if (propiedad.getId() != null) {
            Propiedad anterior = propiedadService.buscarPorId(propiedad.getId());

            // Valida que el ID exista
            if (anterior == null) {
                return "redirect:/gestion/propiedades";
            }
            propiedad.setFoto(anterior.getFoto());
        }

        // Si subio foto nueva, se guarda
        if (archivo != null && !archivo.isEmpty()) {
            propiedad.setFoto(propiedadService.guardarFoto(archivo));
        }

        // Saca los espacios q sobran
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