package com.example.SistemaOcorrencias.controller;

import com.example.SistemaOcorrencias.model.Professor;
import com.example.SistemaOcorrencias.repository.ProfessorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/professores")
public class ProfessorController {

    @Autowired
    private ProfessorRepository repository;

    @GetMapping
    public String listar(Model model) {

        model.addAttribute("professores", repository.findAll());

        return "professores";
    }

    @GetMapping("/novo")
    public String novo(Model model) {

        model.addAttribute("professor", new Professor());

        return "novo-professor";
    }

    @PostMapping
    public String salvar(@ModelAttribute Professor professor) {

        repository.save(professor);

        return "redirect:/professores";
    }
}
