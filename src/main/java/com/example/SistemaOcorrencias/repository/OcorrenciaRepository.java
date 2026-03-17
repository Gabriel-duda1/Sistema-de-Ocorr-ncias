package com.example.SistemaOcorrencias.repository;

import com.example.SistemaOcorrencias.model.Estudante;
import com.example.SistemaOcorrencias.model.Ocorrencia;
import com.example.SistemaOcorrencias.model.Professor;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface OcorrenciaRepository extends JpaRepository<Ocorrencia, Integer> {

    List<Ocorrencia> findByProfessor(Professor professor);
    List<Ocorrencia> findByEstudante(Estudante estudante);

    List<Ocorrencia> findByProfessorIsNotNull();
    List<Ocorrencia> findByEstudanteIsNotNull();
}