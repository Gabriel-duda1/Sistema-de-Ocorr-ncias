package com.example.SistemaOcorrencias.controller;

import com.example.SistemaOcorrencias.model.Estudante;
import com.example.SistemaOcorrencias.repository.EstudanteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/estudantes")
public class EstudanteController {

    @Autowired
    private EstudanteRepository repository;

    @GetMapping
    public String listar(Model model) {

        model.addAttribute("estudantes", repository.findAll());

        return "estudantes";
    }

    @GetMapping("/novo")
    public String novo(Model model) {

        model.addAttribute("estudante", new Estudante());

        return "novo-estudante";
    }

    @PostMapping
    public String salvar(@ModelAttribute Estudante estudante) {

        repository.save(estudante);

        return "redirect:/estudantes";
    }
}
