package com.example.SistemaOcorrencias.controller;

import com.example.SistemaOcorrencias.model.Professor;
import com.example.SistemaOcorrencias.model.Estudante;
import com.example.SistemaOcorrencias.repository.ProfessorRepository;
import com.example.SistemaOcorrencias.repository.EstudanteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/cadastro")
public class CadastroController {

    @Autowired
    private ProfessorRepository professorRepository;

    @Autowired
    private EstudanteRepository estudanteRepository;

    @GetMapping("/professor")
    public String cadastroProfessor(Model model){
        model.addAttribute("professor", new Professor());
        return "cadastroProfessor";
    }

    @PostMapping("/professor")
    public String salvarProfessor(@ModelAttribute Professor professor){
        professorRepository.save(professor);
        return "redirect:/";
    }

    @GetMapping("/estudante")
    public String cadastroEstudante(Model model){
        model.addAttribute("estudante", new Estudante());
        return "cadastroEstudante";
    }

    @PostMapping("/estudante")
    public String salvarEstudante(@ModelAttribute Estudante estudante){
        estudanteRepository.save(estudante);
        return "redirect:/";
    }

}