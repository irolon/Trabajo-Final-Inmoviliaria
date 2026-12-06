package com.inmobiliaria.inmobiliaria.controller;

import com.inmobiliaria.inmobiliaria.model.Rol;
import com.inmobiliaria.inmobiliaria.model.Usuario;
import com.inmobiliaria.inmobiliaria.service.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.security.Principal;

@Controller
@RequestMapping("/admin/usuarios")
public class AdminUsuarioController {

    @Autowired
    private UsuarioService usuarioService;

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("usuarios", usuarioService.listarTodos());
        return "admin/usuarios";
    }

    @GetMapping("/nuevo")
    public String nuevo(Model model) {
        model.addAttribute("usuario", new Usuario());
        return "admin/usuario-formulario";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Long id, Model model) {
        Usuario usuario = usuarioService.buscarPorId(id);

        if (usuario == null) {
            return "redirect:/admin/usuarios";
        }

        model.addAttribute("usuario", usuario);
        return "admin/usuario-formulario";
    }

    // Sirve para crear y para editar: si viene un id es una edición
    @PostMapping("/guardar")
    public String guardar(@RequestParam(required = false) Long id,
                          @RequestParam String username,
                          @RequestParam String password,
                          @RequestParam Rol rol,
                          Principal principal,
                          Model model) {
        username = username.trim();

        Usuario usuario = null;
        if (id != null) {
            usuario = usuarioService.buscarPorId(id);
            if (usuario == null) {
                return "redirect:/admin/usuarios";
            }
        }

        Usuario otro = usuarioService.buscarPorUsername(username);
        String error = null;

        if (username.isBlank() || username.length() > 50) {
            error = "El usuario es obligatorio y puede tener hasta 50 caracteres";
        } else if (usuario == null && password.isBlank()) {
            error = "La contraseña es obligatoria";
        } else if (!password.isBlank() && (password.length() < 6 || password.length() > 30)) {
            error = "La contraseña tiene que tener entre 6 y 30 caracteres";
        } else if (otro != null && !otro.getId().equals(id)) {
            error = "Ese usuario ya existe";
        } else if (usuario != null && usuario.getUsername().equals(principal.getName()) && rol != Rol.ADMIN) {
            error = "No podés sacarte el rol de administrador";
        }

        // Si hay un error vuelve al formulario con lo que había escrito
        if (error != null) {
            Usuario datos = new Usuario(username, null, rol);
            datos.setId(id);
            model.addAttribute("usuario", datos);
            model.addAttribute("error", error);
            return "admin/usuario-formulario";
        }

        if (usuario == null) {
            usuarioService.crearUsuario(username, password, rol);
        } else {
            usuarioService.editarUsuario(usuario, username, password, rol);
        }
        return "redirect:/admin/usuarios";
    }

    @PostMapping("/estado/{id}")
    public String cambiarEstado(@PathVariable Long id, Principal principal, RedirectAttributes redirect) {
        Usuario usuario = usuarioService.buscarPorId(id);

        if (usuario != null) {
            if (usuario.getUsername().equals(principal.getName())) {
                redirect.addFlashAttribute("error", "No podés desactivar tu propio usuario");
            } else {
                usuarioService.cambiarEstado(usuario);
            }
        }
        return "redirect:/admin/usuarios";
    }
}