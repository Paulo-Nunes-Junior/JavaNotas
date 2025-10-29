package com.br.notas.repository;

// Importa JpaRepository do Spring Data JPA
import org.springframework.data.jpa.repository.JpaRepository;

// Importa a entidade Nota
import com.br.notas.entity.Nota;

// Importa List para retornar múltiplas notas
import java.util.List;

// Define a interface do repositório para a entidade Nota
// JpaRepository<Nota, Long> significa que esta interface vai gerenciar a entidade Nota
// e o tipo do ID é Long
public interface NotaRepository extends JpaRepository<Nota, Long> {

    // Método personalizado para buscar todas as notas de um aluno pelo ID do aluno
    // O Spring Data JPA gera a query automaticamente com base no nome do método
    List<Nota> findByAlunoId(Long alunoId);

    List<Nota> findByAlunoNome(String nome);
}
