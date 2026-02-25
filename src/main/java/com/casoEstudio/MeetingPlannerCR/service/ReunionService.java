/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.casoEstudio.MeetingPlannerCR.service;

import com.casoEstudio.MeetingPlannerCR.model.Reunion;  
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;


@Service
public class ReunionService {

    private final List<Reunion> reuniones = new ArrayList<>();
    private Long contadorId = 1L;

    public void guardarReunion(Reunion reunion) {
        reunion.setId(contadorId++);
        reuniones.add(reunion);
    }

    public List<Reunion> listarReuniones() {
        return reuniones;
    }
}
