package com.inmobiliaria.inmobiliaria.controller;

import com.inmobiliaria.inmobiliaria.service.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class RegistroController {

    @Autowired
    private UsuarioService usuarioService;

    // Muestra el formulario
    @GetMapping("/registro")
    public String mostrarFormulario() {
        return "registro";
    }

    // Recibe los datos del formulario
    @PostMapping("/registro")
    public String registrar(@RequestParam String username, @RequestParam String password, Model model) {
        String error = null;
        username = username.trim();

        if (username.isBlank() || username.length() > 50) {
            error = "El usuario es obligatorio y puede tener hasta 50 caracteres";
        } else if (password.isBlank() || password.length() < 6 || password.length() > 30) {
            error = "La contraseña tiene que tener entre 6 y 30 caracteres";
        } else if (usuarioService.buscarPorUsername(username) != null) {
            error = "Ese usuario ya existe";
        }

        // Si hay un error vuelve al formulario
        if (error != null) {
            model.addAttribute("error", error);
            model.addAttribute("username", username);
            return "registro";
        }

        usuarioService.registrarCliente(username, password);
        return "redirect:/login";
    }
}