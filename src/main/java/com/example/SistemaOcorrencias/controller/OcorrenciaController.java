package com.example.SistemaOcorrencias.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.example.SistemaOcorrencias.model.Estudante;
import com.example.SistemaOcorrencias.model.Ocorrencia;
import com.example.SistemaOcorrencias.model.Professor;
import com.example.SistemaOcorrencias.repository.EstudanteRepository;
import com.example.SistemaOcorrencias.repository.OcorrenciaRepository;
import com.example.SistemaOcorrencias.repository.ProfessorRepository;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/ocorrencias")
public class OcorrenciaController {

    @Autowired
    private OcorrenciaRepository ocorrenciaRepository;

    @Autowired
    private ProfessorRepository professorRepository;

    @Autowired
    private EstudanteRepository estudanteRepository;

    @GetMapping("/nova")
    public String nova(HttpSession session, Model model) {

        Object usuario = session.getAttribute("usuarioLogado");

        if (usuario == null) {
            return "redirect:/";
        }

        model.addAttribute("ocorrencia", new Ocorrencia());

        if (usuario instanceof Professor) {
            model.addAttribute("estudantes", estudanteRepository.findAll());
        }

        return "novaOcorrencia";
    }

    @PostMapping
    public String salvar(@ModelAttribute Ocorrencia ocorrencia,
            HttpSession session) {

        Object usuario = session.getAttribute("usuarioLogado");

        if (usuario instanceof Professor) {

            Professor professor = (Professor) usuario;
            ocorrencia.setProfessor(professor);

        } else {

            Estudante estudante = (Estudante) usuario;
            ocorrencia.setEstudante(estudante);
        }

        ocorrenciaRepository.save(ocorrencia);

        return "redirect:/feed";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Integer id,
            HttpSession session,
            Model model) {

        Ocorrencia ocorrencia = ocorrenciaRepository.findById(id).orElse(null);

        Object usuario = session.getAttribute("usuarioLogado");

        if (ocorrencia == null || usuario == null) {
            return "redirect:/feed";
        }

        if (usuario instanceof Professor) {

            Professor professor = (Professor) usuario;

            if (!ocorrencia.getProfessor().getCodigo().equals(professor.getCodigo())) {
                return "redirect:/feed";
            }

            model.addAttribute("ocorrencia", ocorrencia);

            return "editarOcorrencia";
        }

        return "redirect:/feed";
    }

    @PostMapping("/editar")
    public String salvarEdicao(@ModelAttribute Ocorrencia ocorrencia, HttpSession session) {
        Object usuario = session.getAttribute("usuarioLogado");

        if (usuario instanceof Professor) {
            Professor professor = (Professor) usuario;

            Ocorrencia original = ocorrenciaRepository.findById(ocorrencia.getId()).orElse(null);

            if (original != null) {
                ocorrencia.setProfessor(professor);

                if (ocorrencia.getEstudante() == null) {
                    ocorrencia.setEstudante(original.getEstudante());
                }

                ocorrenciaRepository.save(ocorrencia);
            }
        }
        return "redirect:/feed";
    }

    @GetMapping("/excluir/{id}")
    public String excluir(@PathVariable Integer id,
            HttpSession session) {

        Ocorrencia ocorrencia = ocorrenciaRepository.findById(id).orElse(null);

        Object usuario = session.getAttribute("usuarioLogado");

        if (ocorrencia == null || usuario == null) {
            return "redirect:/feed";
        }

        if (usuario instanceof Professor) {

            Professor professor = (Professor) usuario;

            if (ocorrencia.getProfessor().getCodigo().equals(professor.getCodigo())) {
                ocorrenciaRepository.deleteById(id);
            }
        }

        return "redirect:/feed";
    }

}
