package com.example.SistemaOcorrencias.controller;

import com.example.SistemaOcorrencias.model.Estudante;
import com.example.SistemaOcorrencias.model.Professor;
import com.example.SistemaOcorrencias.repository.EstudanteRepository;
import com.example.SistemaOcorrencias.repository.ProfessorRepository;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class PerfilController {

    @Autowired
    private EstudanteRepository estudanteRepository;

    @Autowired
    private ProfessorRepository professorRepository;

    @GetMapping("/perfil")
    public String meuPerfil(HttpSession session, Model model) {
        Object usuario = session.getAttribute("usuarioLogado");
        if (usuario == null) return "redirect:/login";
        
        model.addAttribute("usuario", usuario);
        return "perfil";
    }

    @GetMapping("/perfil/editar")
    public String editarPerfil(HttpSession session, Model model) {
        Object usuario = session.getAttribute("usuarioLogado");
        if (usuario == null) return "redirect:/login";

        model.addAttribute("usuario", usuario);
        return "editarPerfil";
    }

    @PostMapping("/perfil/editar/estudante")
    public String salvarEstudante(@ModelAttribute Estudante estudante, HttpSession session) {
        estudanteRepository.save(estudante);
        session.setAttribute("usuarioLogado", estudante);
        return "redirect:/perfil";
    }

    @PostMapping("/perfil/editar/professor")
    public String salvarProfessor(@ModelAttribute Professor professor, HttpSession session) {
        professorRepository.save(professor);
        session.setAttribute("usuarioLogado", professor);
        return "redirect:/perfil";
    }
}