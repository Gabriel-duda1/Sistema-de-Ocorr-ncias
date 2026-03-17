package com.example.SistemaOcorrencias.controller;

import com.example.SistemaOcorrencias.repository.ProfessorRepository;
import com.example.SistemaOcorrencias.repository.EstudanteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/usuarios")
public class UsuarioController {

    @Autowired
    private ProfessorRepository professorRepository;

    @Autowired
    private EstudanteRepository estudanteRepository;

    @GetMapping("/professores")
    public String listarProfessores(Model model){

        model.addAttribute("professores", professorRepository.findAll());

        return "listaProfessores";
    }

    @GetMapping("/estudantes")
    public String listarEstudantes(Model model){

        model.addAttribute("estudantes", estudanteRepository.findAll());

        return "listaEstudantes";
    }
}