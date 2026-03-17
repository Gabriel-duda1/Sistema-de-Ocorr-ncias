package com.example.SistemaOcorrencias.repository;

import com.example.SistemaOcorrencias.model.Estudante;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EstudanteRepository extends JpaRepository<Estudante, String> {
}