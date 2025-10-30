package com.br.notas.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import java.util.List;
import java.util.stream.Collectors;
import com.br.notas.entity.Aluno;
import com.br.notas.entity.Nota;

@Schema(description = "Dados do aluno retornados pela API, incluindo suas notas e média")
public class AlunoResponse {

    @Schema(example = "João Silva", description = "Nome completo do aluno")
    private String nome;

    @Schema(example = "8.3", description = "Média das notas do aluno")
    private Double media;

    @Schema(description = "Lista de valores das notas do aluno")
    private List<Double> notas;

    // Construtor que converte a entidade Aluno em DTO limpo
    public AlunoResponse(Aluno aluno) {
        this.nome = aluno.getNome();

        // Extrai apenas os valores das notas
        this.notas = aluno.getNotas()
                .stream()
                .map(Nota::getValor)
                .collect(Collectors.toList());

        this.media = calcularMedia();
    }

    private Double calcularMedia() {
        if (notas == null || notas.isEmpty())
            return 0.0;
        return notas.stream().mapToDouble(Double::doubleValue).average().orElse(0.0);
    }

    public String getNome() {
        return nome;
    }

    public Double getMedia() {
        return media;
    }

    public List<Double> getNotas() {
        return notas;
    }
}
