package com.br.notas.dto;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Dados do aluno retornados pela API")
public class AlunoResponse {
    @Schema(example = "João Silva", description = "Nome completo do aluno")
    private String nome;

    public AlunoResponse(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }
}
