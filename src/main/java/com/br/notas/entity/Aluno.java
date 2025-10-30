package com.br.notas.entity;

import jakarta.persistence.*; // Importa anotações do JPA para mapear a entidade no banco de dados
import java.util.List; // Importa List para armazenar múltiplas notas
import com.fasterxml.jackson.annotation.JsonIgnore; // Importa anotação para ignorar campos na serialização JSON
import io.swagger.v3.oas.annotations.media.Schema; // Importa anotação do Swagger para documentação da API

@Entity // Define que esta classe é uma entidade JPA
@Table(name = "aluno") // Define o nome da tabela no banco de dados
@Schema(description = "Representa um aluno") // Descrição para documentação no Swagger
public class Aluno {

    @Id // Campo ID, chave primária

    @GeneratedValue(strategy = GenerationType.IDENTITY) // Define que o valor do ID será gerado automaticamente pelo
                                                        // banco
    private Long id;

    @Schema(example = "João Silva", description = "Nome completo do aluno") // Campo nome do aluno, exibido no Swagger
                                                                            // com exemplo

    @Column(unique = true) // Define que o nome deve ser único no banco
    private String nome;

    @OneToMany(mappedBy = "aluno", cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    private List<Nota> notas; // fetch é utilizado para carregar automaticamente as notas junto com o aluno.
                              // Relacionamento OneToMany: um aluno possui várias notas

    @Schema(description = "Lista de notas do aluno") // Descrição para o Swagger

    @JsonIgnore // Ignora este campo na serialização JSON para evitar repetição/loop infinito

    // Getter para o ID
    public Long getId() {
        return id;
    }

    // Setter para o ID
    public void setId(Long id) {
        this.id = id;
    }

    // Getter para o nome
    public String getNome() {
        return nome;
    }

    // Setter para o nome
    public void setNome(String nome) {
        this.nome = nome;
    }

    // Getter para a lista de notas
    public List<Nota> getNotas() {
        return notas;
    }

    // Setter para a lista de notas
    public void setNotas(List<Nota> notas) {
        this.notas = notas;
    }
}
