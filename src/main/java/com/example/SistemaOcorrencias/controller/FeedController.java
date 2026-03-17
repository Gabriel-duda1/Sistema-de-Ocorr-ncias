package com.example.SistemaOcorrencias.controller;

import com.example.SistemaOcorrencias.model.*;
import com.example.SistemaOcorrencias.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import java.util.List;
@Controller

public class FeedController {
    @Autowired

    private OcorrenciaRepository ocorrenciaRepository;

    @GetMapping("/feed")
public String exibirFeed(@RequestParam(name="tipo", required=false) String tipo, Model model) {
    List<Ocorrencia> lista;

    if ("prof".equals(tipo)) {
        lista = ocorrenciaRepository.findByProfessorIsNotNull();
    } else if ("aluno".equals(tipo)) {
        lista = ocorrenciaRepository.findByEstudanteIsNotNull();
    } else {
        lista = ocorrenciaRepository.findAll(); // Mostra tudo se não filtrar
    }

    model.addAttribute("ocorrencias", lista);
    return "feed";
}


}