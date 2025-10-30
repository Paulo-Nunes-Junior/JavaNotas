package com.br.notas.controller;

import com.br.notas.dto.AlunoRequest;
import com.br.notas.dto.AlunoResponse;
import com.br.notas.entity.Aluno;
import com.br.notas.repository.AlunoRepository;

import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/alunos")
@Tag(name = "Alunos", description = "Gerencia alunos")
@CrossOrigin("*")
public class AlunoController {

    private final AlunoRepository alunoRepository;

    public AlunoController(AlunoRepository alunoRepository) {
        this.alunoRepository = alunoRepository;
    }

    // CREATE
    @PostMapping("/salvar")
    public ResponseEntity<?> criarAluno(@RequestBody AlunoRequest request) {
        try {
            Aluno aluno = new Aluno();
            aluno.setNome(request.getNome());
            Aluno novoAluno = alunoRepository.save(aluno);
            return ResponseEntity.ok(novoAluno);
        } catch (DataIntegrityViolationException e) {
            return ResponseEntity
                    .badRequest()
                    .body("Já existe um aluno cadastrado com esse nome: " + request.getNome());
        }
    }

    // READ - Listar todos
    @GetMapping("/listar")
    public ResponseEntity<List<AlunoResponse>> listarAlunos() {
        List<AlunoResponse> resposta = alunoRepository.findAll()
                .stream()
                .map(AlunoResponse::new)
                .toList();
        return ResponseEntity.ok(resposta);
    }

    // READ - Buscar por ID
    @GetMapping("/buscarPorId/{id}")
    public ResponseEntity<?> buscarAluno(@PathVariable Long id) {
        Optional<Aluno> alunoOpt = alunoRepository.findById(id);
        if (alunoOpt.isPresent()) {
            return ResponseEntity.ok(new AlunoResponse(alunoOpt.get()));
        } else {
            return ResponseEntity.status(404).body("Aluno não encontrado");
        }
    }

    // UPDATE
    @PutMapping("/atualizarPorId/{id}")
    public ResponseEntity<?> atualizarAluno(@PathVariable Long id, @RequestBody AlunoRequest request) {
        Optional<Aluno> alunoOpt = alunoRepository.findById(id);
        if (alunoOpt.isPresent()) {
            Aluno aluno = alunoOpt.get();
            aluno.setNome(request.getNome());
            Aluno atualizado = alunoRepository.save(aluno);
            return ResponseEntity.ok(atualizado);
        } else {
            return ResponseEntity.status(404).body("Aluno não encontrado");
        }
    }

    // DELETE por ID
    @DeleteMapping("/deletarPorId/{id}")
    public ResponseEntity<String> deletarAlunoPorId(@PathVariable Long id) {
        if (alunoRepository.existsById(id)) {
            alunoRepository.deleteById(id);
            return ResponseEntity.ok("Aluno deletado com sucesso.");
        } else {
            return ResponseEntity.status(404).body("Aluno não encontrado");
        }
    }

    // DELETE por Nome
    @DeleteMapping("/deletarPornome/{nome}")
    public ResponseEntity<String> deletarAlunoPorNome(@PathVariable String nome) {
        Aluno aluno = alunoRepository.findByNome(nome);
        if (aluno != null) {
            alunoRepository.delete(aluno);
            return ResponseEntity.ok("Aluno " + nome + " deletado com sucesso.");
        } else {
            return ResponseEntity.status(404).body("Aluno não encontrado com o nome: " + nome);
        }
    }

    // UPDATE - Atualizar aluno pelo nome antigo
    @PutMapping("/atualizarPorNome")
    public ResponseEntity<String> atualizarPorNome(
            @RequestParam String nomeAntigo,
            @RequestParam String novoNome) {

        int linhasAfetadas = alunoRepository.atualizarAlunoNome(nomeAntigo, novoNome);

        if (linhasAfetadas > 0) {
            return ResponseEntity.ok("Nome atualizado com sucesso!");
        } else {
            return ResponseEntity.status(404).body("Nenhum aluno encontrado com o nome informado.");
        }
    }
}
