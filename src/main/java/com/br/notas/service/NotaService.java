package com.br.notas.service;

import com.br.notas.entity.Aluno;
import com.br.notas.entity.Nota;
import com.br.notas.repository.AlunoRepository;
import com.br.notas.repository.NotaRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class NotaService {

    private final NotaRepository notaRepository;
    private final AlunoRepository alunoRepository;

    public NotaService(NotaRepository notaRepository, AlunoRepository alunoRepository) {
        this.notaRepository = notaRepository;
        this.alunoRepository = alunoRepository;
    }

    // ======================================
    // Adicionar nota para um aluno
    // ======================================
    public Nota adicionarNota(Long alunoId, Double valor) {
        Aluno aluno = alunoRepository.findById(alunoId)
                .orElseThrow(() -> new RuntimeException("Aluno não encontrado"));

        Nota nota = new Nota();
        nota.setAluno(aluno);
        nota.setValor(valor);

        return notaRepository.save(nota);
    }

    // ======================================
    // Listar todas as notas de um aluno por ID
    // ======================================
    public List<Nota> listarNotasPorAluno(Long alunoId) {
        return notaRepository.findByAlunoId(alunoId);
    }

    // ======================================
    // Calcular a média das notas de um aluno
    // ======================================
    public Double calcularMedia(Long alunoId) {
        List<Nota> notas = notaRepository.findByAlunoId(alunoId);

        return notas.stream()
                .mapToDouble(Nota::getValor)
                .average()
                .orElse(0.0);
    }

    // ======================================
    // Buscar notas pelo nome do aluno
    // ======================================
    public List<Nota> listarNotasPorAlunoNome(String nome) {
        return notaRepository.findByAlunoNome(nome);
    }

    // ======================================
    // Método não implementado (exemplo)
    // ======================================
    public List<Nota> listarTodasNotas() {
        throw new UnsupportedOperationException("Unimplemented method 'listarTodasNotas'");
    }

    // ======================================
    // Método não implementado (exemplo)
    // ======================================
    public void deletarNota(Long id) {
        throw new UnsupportedOperationException("Unimplemented method 'deletarNota'");
    }

    // ======================================
    // Método save não implementado (exemplo)
    // ======================================
    public Nota save(Nota nota) {
        return notaRepository.save(nota);
    }

}
