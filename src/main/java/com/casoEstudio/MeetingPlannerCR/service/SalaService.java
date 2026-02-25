/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.casoEstudio.MeetingPlannerCR.service;

import com.casoEstudio.MeetingPlannerCR.model.Sala;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class SalaService {

    private final List<Sala> salas = new ArrayList<>();
    private Long contador = 1L;

    public void guardar(Sala sala) {
        sala.setId(contador++);
        salas.add(sala);
    }

    public List<Sala> listarSalas() {
        return salas;
    }

    public Sala obtenerSalaPorId(Long id) {
        return salas.stream()
                .filter(s -> s.getId().equals(id))
                .findFirst()
                .orElse(null);
    }
}
