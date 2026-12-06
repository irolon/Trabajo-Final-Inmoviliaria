package com.inmobiliaria.inmobiliaria.controller;

import com.inmobiliaria.inmobiliaria.model.Consulta;
import com.inmobiliaria.inmobiliaria.service.ConsultaService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.ArrayList;
import java.util.List;

@Controller
public class ContactoController {

    @Autowired
    private ConsultaService consultaService;

    @GetMapping("/contacto")
    public String mostrarFormulario(Model model) {
        model.addAttribute("consulta", new Consulta());
        return "contacto";
    }
    
    @PostMapping("/contacto")
    public String enviar(@Valid @ModelAttribute("consulta") Consulta consulta,
                         BindingResult resultado,
                         Model model,
                         RedirectAttributes redirect) {
        if (resultado.hasErrors()) {
            List<String> errores = new ArrayList<>();

            for (FieldError error : resultado.getFieldErrors()) {
                if (error.isBindingFailure()) {
                    errores.add("El dato ingresado en " + error.getField() + " no es válido");
                } else {
                    errores.add(error.getDefaultMessage());
                }
            }

            model.addAttribute("errores", errores);
            return "contacto";
        }


        Consulta nueva = new Consulta(consulta.getNombre().trim(), consulta.getEmail().trim(),
                consulta.getMensaje().trim(), null, null);
        consultaService.guardar(nueva);

        redirect.addFlashAttribute("enviado", "Gracias por escribirnos, te vamos a responder a la brevedad");
        return "redirect:/contacto";
    }
}