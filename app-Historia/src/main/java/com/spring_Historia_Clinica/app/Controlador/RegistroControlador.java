package com.spring_Historia_Clinica.app.Controlador;

import com.spring_Historia_Clinica.app.Entidad.Registro;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/registro")
public class RegistroControlador {

    // Pagina de registro
    @GetMapping
    public String registroHistoria(Model model) {
        model.addAttribute("registro", new Registro());
        return "pages/registro";
    }

    // Formulario
    @GetMapping("/formulario")
    public String formularioRegistro(Model model) {
        model.addAttribute("registro", new Registro());
        return "pages/registro"; //
    }

    // Guardar
    @PostMapping("/enviar")
    public String guardarRegistro(@Valid @ModelAttribute Registro registro, BindingResult bindingResult, Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("errores", bindingResult.getAllErrors());
            return "pages/registro";
        } else {
            model.addAttribute("registro", registro);
            return "pages/historia_clinica";
        }
    }

    // Historia Clinica
    @GetMapping("/historia_clinica")
    public String verHistoriaClinica(Model model) {
        model.addAttribute("registro", new Registro());
        return "pages/historia_clinica";
    }
}