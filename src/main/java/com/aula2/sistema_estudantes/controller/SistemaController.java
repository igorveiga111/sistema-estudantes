package com.aula2.sistema_estudantes.controller;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;

@RestController
public class SistemaController {

    @GetMapping("/api/sistema/info")
    public String infoSistema(){
        return """
               Sistema: Sistema de Cadastro de Estudantes
               Versão: 1.0
               Data/Hora: %s
               Status: operacional
               """.formatted(LocalDateTime.now());

    }
}
