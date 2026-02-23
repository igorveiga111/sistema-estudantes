package com.aula2.sistema_estudantes.controller;

import org.springframework.web.bind.annotation.*;

import  java.util.List;

@RestController
@RequestMapping("/api/estudantes")
public class EstudanteController {

    private final List<String> estudantes = List.of(
            "Matrícula: 2026001 | Nome: Luis Silva | Curso: Engenharia de Software | Semestre: 3",
            "Matrícula: 2026002 | Nome: Diego Correia | Curso: Ciência da Computação | Semestre: 5",
            "Matrícula: 2026003 | Nome: Felipe Santos | Curso: Sistemas de Informação | Semestre: 2"
    );

    @GetMapping("/{matricula}")
    public String buscarEstudante(@PathVariable int matricula){
        return estudantes.stream()
                .filter(e -> e.contains("Matrícula: " + matricula))
                .findFirst()
                .orElse("Estudante não encontrado");
    }

    @GetMapping("/situacao/{matricula}")
    public String situacaoMatricula(@PathVariable int matricula){
        if (matricula == 2026001 || matricula == 2026002) {
            return "Situação da matrícula: ATIVA";
        }
        return "Situação da matrícula: TRANCADA";
        }
    }

