package com.aula2.sistema_estudantes.controller;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cursos")
public class CursoController {

    private final List<String> cursos = List.of(
            "Engenharia de Software",
            "Ciência da Computação",
            "Sistemas de Informações",
            "Análise e Desenvolvimento de Sistemas",
            "Engenharia da Computação"

    );

    @GetMapping
    public List<String> listarCursos() {
        return cursos;
    }

    @GetMapping("/{id}")
    public String buscarCursoPorId(@PathVariable int id) {
        if (id < 1 || id > cursos.size()) {
            return "Curso não encontrado";
        }
        return cursos.get(id - 1);
    }
}
