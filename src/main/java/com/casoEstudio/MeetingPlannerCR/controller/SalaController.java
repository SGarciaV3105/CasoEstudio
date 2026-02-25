/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.casoEstudio.MeetingPlannerCR.controller;

import com.casoEstudio.MeetingPlannerCR.model.Sala;
import com.casoEstudio.MeetingPlannerCR.service.SalaService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/salas")
public class SalaController {

    private final SalaService salaService;

    public SalaController(SalaService salaService) {
        this.salaService = salaService;
    }
    
    @GetMapping("/listar")
    public String listarSalas(Model model) {
        model.addAttribute("salas", salaService.listarSalas());
        return "salas/listar";
    }

    @GetMapping("/agregar")
    public String mostrarFormulario(Model model) {
        model.addAttribute("sala", new Sala());
        return "salas/agregar";
    }

    @PostMapping("/guardar")
    public String guardarSala(@ModelAttribute Sala sala) {

        if (sala.getNombre() != null && !sala.getNombre().isBlank()
                && sala.getCapacidad() > 0) {

            salaService.guardar(sala);
        }

        return "redirect:/salas/listar";
    }
}
