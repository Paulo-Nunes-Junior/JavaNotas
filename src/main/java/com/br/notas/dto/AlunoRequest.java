package com.br.notas.dto;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Dados para criar ou atualizar um aluno")
public class AlunoRequest {
    @Schema(example = "João Silva", description = "Nome completo do aluno")
    private String nome;

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }
}
