package com.example.SistemaOcorrencias.controller;

import com.example.SistemaOcorrencias.model.Professor;
import com.example.SistemaOcorrencias.model.Estudante;
import com.example.SistemaOcorrencias.repository.ProfessorRepository;
import com.example.SistemaOcorrencias.repository.EstudanteRepository;

import jakarta.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
public class LoginController {

    @Autowired
    private ProfessorRepository professorRepository;

    @Autowired
    private EstudanteRepository estudanteRepository;

    @GetMapping("/")
    public String home(){
        return "index";
    }

    @PostMapping("/login")
    public String login(
            @RequestParam String login,
            @RequestParam String tipo,
            HttpSession session){

        if(tipo.equals("professor")){

            Professor professor = professorRepository.findById(login).orElse(null);

            if(professor != null){

                session.setAttribute("usuarioLogado", professor);
                session.setAttribute("tipoUsuario", "professor");

                return "redirect:/feed";
            }

        }else{

            Estudante estudante = estudanteRepository.findById(login).orElse(null);

            if(estudante != null){

                session.setAttribute("usuarioLogado", estudante);
                session.setAttribute("tipoUsuario", "estudante");

                return "redirect:/feed";
            }

        }

        return "redirect:/";
    }


    @GetMapping("/logout")
    public String logout(HttpSession session){

        session.invalidate();

        return "redirect:/";
    }

}