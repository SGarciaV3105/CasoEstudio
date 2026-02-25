/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.casoEstudio.MeetingPlannerCR.controller;

import com.casoEstudio.MeetingPlannerCR.model.Reunion;
import com.casoEstudio.MeetingPlannerCR.model.Sala;
import com.casoEstudio.MeetingPlannerCR.service.ReunionService;
import com.casoEstudio.MeetingPlannerCR.service.SalaService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;


@Controller
@RequestMapping("/reuniones")
public class ReunionController {

    private final ReunionService reunionService;
    private final SalaService salaService;

    public ReunionController(ReunionService reunionService, SalaService salaService) {
        this.reunionService = reunionService;
        this.salaService = salaService;
    }

    @GetMapping("/listar")
    public String listar(Model model) {
        model.addAttribute("reuniones", reunionService.listarReuniones());
        return "reuniones/listar";
    }

    @GetMapping("/agregar")
    public String mostrarFormulario(Model model) {
        model.addAttribute("reunion", new Reunion());
        model.addAttribute("salas", salaService.listarSalas());
        return "reuniones/agregar";
    }

    @PostMapping("/guardar")
    public String guardar(@ModelAttribute Reunion reunion) {
        reunionService.guardarReunion(reunion);
        return "redirect:/reuniones/listar";
    }
}