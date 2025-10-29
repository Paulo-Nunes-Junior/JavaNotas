package com.br.notas.dto;

import io.swagger.v3.oas.annotations.media.Schema; // Importa a anotação do Swagger para documentação da API

// Adiciona uma descrição geral do DTO no Swagger
@Schema(description = "Dados necessários para adicionar uma nova nota")
public class NotaRequest {

    // Campo que representa o valor da nota
    @Schema(example = "8.5", description = "Valor da nota atribuída ao aluno")
    private Double valor;

    // Campo que representa o ID do aluno que receberá a nota
    @Schema(example = "1", description = "ID do aluno que receberá a nota")
    private Long alunoId;

    // Getter para retornar o valor da nota
    public Double getValor() {
        return valor;
    }

    // Setter para definir o valor da nota
    public void setValor(Double valor) {
        this.valor = valor;
    }

    // Getter para retornar o ID do aluno
    public Long getAlunoId() {
        return alunoId;
    }

    // Setter para definir o ID do aluno
    public void setAlunoId(Long alunoId) {
        this.alunoId = alunoId;
    }

}
