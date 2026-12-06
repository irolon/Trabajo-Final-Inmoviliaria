package com.inmobiliaria.inmobiliaria.controller;

import com.inmobiliaria.inmobiliaria.model.Consulta;
import com.inmobiliaria.inmobiliaria.model.Propiedad;
import com.inmobiliaria.inmobiliaria.model.Usuario;
import com.inmobiliaria.inmobiliaria.service.ConsultaService;
import com.inmobiliaria.inmobiliaria.service.PropiedadService;
import com.inmobiliaria.inmobiliaria.service.UsuarioService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.ArrayList;
import java.util.List;

@Controller
public class ConsultaController {

    @Autowired
    private ConsultaService consultaService;

    @Autowired
    private PropiedadService propiedadService;

    @Autowired
    private UsuarioService usuarioService;

    // El cliente envia una consulta desde la ficha de la propiedad
    @PostMapping("/propiedades/{id}/consultar")
    public String consultar(@PathVariable Long id,
                            @Valid @ModelAttribute("consulta") Consulta consulta,
                            BindingResult resultado,
                            Principal principal,
                            Model model) {
        Propiedad propiedad = propiedadService.buscarPorId(id);

        if (propiedad == null || !propiedad.isDisponible()) {
            return "redirect:/propiedades";
        }

        if (resultado.hasErrors()) {
            List<String> errores = new ArrayList<>();

            for (FieldError error : resultado.getFieldErrors()) {
                if (error.isBindingFailure()) {
                    errores.add("El dato ingresado en " + error.getField() + " no es válido");
                } else {
                    errores.add(error.getDefaultMessage());
                }
            }

            // Vuelve a la ficha mostrando los errores
            model.addAttribute("propiedad", propiedad);
            model.addAttribute("errores", errores);
            return "propiedad";
        }

        // Armo una consulta nueva: la fecha, el estado y el usuario los pone el sistema
        Usuario usuario = usuarioService.buscarPorUsername(principal.getName());
        Consulta nueva = new Consulta(consulta.getNombre().trim(), consulta.getEmail().trim(),
                consulta.getMensaje().trim(), propiedad, usuario);
        consultaService.guardar(nueva);

        return "redirect:/mis-consultas";
    }

    // El cliente ve solo sus consultas
    @GetMapping("/mis-consultas")
    public String misConsultas(Principal principal, Model model) {
        Usuario usuario = usuarioService.buscarPorUsername(principal.getName());
        model.addAttribute("consultas", consultaService.listarPorUsuario(usuario));
        return "mis-consultas";
    }

    // El agente y el admin ven todas
    @GetMapping("/gestion/consultas")
    public String listar(Model model) {
        model.addAttribute("consultas", consultaService.listarTodas());
        return "gestion/consultas";
    }

    @PostMapping("/gestion/consultas/responder/{id}")
    public String responder(@PathVariable Long id) {
        Consulta consulta = consultaService.buscarPorId(id);

        if (consulta != null) {
            consultaService.marcarRespondida(consulta);
        }
        return "redirect:/gestion/consultas";
    }

    // Solo el admin puede eliminar
    @PostMapping("/admin/consultas/eliminar/{id}")
    public String eliminar(@PathVariable Long id) {
        consultaService.eliminar(id);
        return "redirect:/gestion/consultas";
    }
}