package com.inmobiliaria.inmobiliaria.controller;

import org.springframework.http.HttpStatus;
import org.springframework.ui.Model;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.MissingServletRequestParameterException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

// Atrapa los errores de todos los controllers
@ControllerAdvice
public class ManejadorErrores {

    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public String datoInvalido(Model model) {
        model.addAttribute("mensaje", "El dato ingresado no es valido");
        return "error/400";
    }

    @ExceptionHandler(MissingServletRequestParameterException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public String faltaDato(Model model) {
        model.addAttribute("mensaje", "Faltan completar datos del formulario");
        return "error/400";
    }

    @ExceptionHandler(HttpRequestMethodNotSupportedException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public String metodoInvalido(Model model) {
        model.addAttribute("mensaje", "No se puede entrar a esa direccion");
        return "error/400";
    }
}