package com.imc.controllers;

import com.imc.model.Persona;
import com.imc.service.ServiceIMC;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class ControllerIMC {

    @Autowired
    private ServiceIMC serviceIMC;

    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("personas", serviceIMC.listarTodos());
        return "index";
    }

    @GetMapping("/form")
    public String mostrarFormulario(Model model) {
        model.addAttribute("persona", new Persona());
        return "form";
    }

    @PostMapping("/calcular")
    public String calcular(@ModelAttribute Persona persona, Model model) {
        double imc = serviceIMC.calcularIMC(persona.getPeso(), persona.getAltura());
        double imcRedondeado = Math.round(imc * 100.0) / 100.0;
        persona.setImc(imcRedondeado);
        String clasificacion = serviceIMC.clasificarIMC(imc);
        model.addAttribute("persona", persona);
        model.addAttribute("clasificacion", clasificacion);
        return "resultado";
    }

    @PostMapping("/guardar")
    public String guardar(@ModelAttribute Persona persona) {
        serviceIMC.insertar(persona);
        return "redirect:/";
    }
}
