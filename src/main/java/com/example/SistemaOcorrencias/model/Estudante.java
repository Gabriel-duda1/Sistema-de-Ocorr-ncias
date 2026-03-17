package com.example.SistemaOcorrencias.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Estudante {

    @Id
    private String matricula;

    private String nome;

    private String curso;

    private int anoEntrada;

    public Estudante() {}

    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCurso() {
        return curso;
    }

    public void setCurso(String curso) {
        this.curso = curso;
    }

    public int getAnoEntrada() {
        return anoEntrada;
    }

    public void setAnoEntrada(int anoEntrada) {
        this.anoEntrada = anoEntrada;
    }
}