package com.br.notas.repository;

// Importa JpaRepository do Spring Data JPA
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

// Importa a entidade Aluno
import com.br.notas.entity.Aluno;

import jakarta.transaction.Transactional;

// Define a interface do repositório para a entidade Aluno
// JpaRepository<Aluno, Long> significa que esta interface vai gerenciar a entidade Aluno
// e o tipo do ID é Long
public interface AlunoRepository extends JpaRepository<Aluno, Long> {

    // Método personalizado para buscar um aluno pelo nome
    // O Spring Data JPA interpreta o nome do método e gera a query automaticamente
    Aluno findByNome(String nome);

    void deleteByNome(String nome);

    @Modifying
    @Transactional
    @Query("UPDATE Aluno a SET a.nome = :novoNome WHERE a.nome = :nomeAntigo")
    int atualizarAlunoNome(@Param("nomeAntigo") String nomeAntigo, @Param("novoNome") String novoNome);

}