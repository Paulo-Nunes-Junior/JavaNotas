package com.br.notas.entity;

// Importa anotações do Swagger para documentação da API
import io.swagger.v3.oas.annotations.media.Schema;

// Importa anotações JPA para mapear a entidade no banco de dados
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

// Define que esta classe é uma entidade JPA
@Entity

// Define o nome da tabela no banco de dados
@Table(name = "nota")

// Descrição para documentação no Swagger
@Schema(description = "Nota atribuída a um aluno")
public class Nota {

    // Campo ID, chave primária
    @Id

    // Define que o valor do ID será gerado automaticamente pelo banco
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Campo valor da nota, exibido no Swagger com exemplo
    @Schema(example = "8.5", description = "Valor da nota")
    private Double valor;

    // Relacionamento ManyToOne: várias notas podem pertencer a um mesmo aluno
    @ManyToOne

    // Define a coluna que faz o join com a tabela Aluno
    @JoinColumn(name = "aluno_id")
    private Aluno aluno;

    // Getter para o ID
    public Long getId() {
        return id;
    }

    // Setter para o ID
    public void setId(Long id) {
        this.id = id;
    }

    // Getter para o valor da nota
    public Double getValor() {
        return valor;
    }

    // Setter para o valor da nota
    public void setValor(Double valor) {
        this.valor = valor;
    }

    // Getter para o aluno associado à nota
    public Aluno getAluno() {
        return aluno;
    }

    // Setter para o aluno associado à nota
    public void setAluno(Aluno aluno) {
        this.aluno = aluno;
    }
}
