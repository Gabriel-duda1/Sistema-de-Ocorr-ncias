package com.example.SistemaOcorrencias.repository;

import com.example.SistemaOcorrencias.model.Professor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProfessorRepository extends JpaRepository<Professor, String> {
}