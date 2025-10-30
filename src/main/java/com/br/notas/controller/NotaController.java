package com.br.notas.controller;

import com.br.notas.dto.NotaRequest;
import com.br.notas.entity.Nota;
import com.br.notas.service.NotaService;

import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/notas")
@Tag(name = "Notas", description = "Gerencia notas dos alunos")
@CrossOrigin("*")
public class NotaController {

    private final NotaService notaService;

    public NotaController(NotaService notaService) {
        this.notaService = notaService;
    }

    // CREATE - Criar nota
    @PostMapping("/salvar/aluno/{id}")
    public ResponseEntity<?> criarNota(@RequestBody NotaRequest request) {
        try {
            Nota novaNota = notaService.adicionarNota(request.getAlunoId(), request.getValor());
            return ResponseEntity.ok(novaNota);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Erro ao criar nota: " + e.getMessage());
        }
    }

    // READ - Listar todas as notas de um aluno pelo ID
    @GetMapping("/listarAlunos/{id}")
    public ResponseEntity<?> listarNotasPorAluno(@PathVariable Long id) {
        try {
            List<Nota> notas = notaService.listarNotasPorAluno(id);
            return ResponseEntity.ok(notas);
        } catch (Exception e) {
            return ResponseEntity.status(404).body("Aluno não encontrado ou sem notas");
        }
    }

    // READ - Listar notas de um aluno pelo nome
    @GetMapping("/buscarNotasPorNome/{nome}")
    public ResponseEntity<?> listarNotasPorAlunoNome(@PathVariable String nome) {
        try {
            List<Nota> notas = notaService.listarNotasPorAlunoNome(nome);
            return ResponseEntity.ok(notas);
        } catch (Exception e) {
            return ResponseEntity.status(404).body("Aluno não encontrado ou sem notas");
        }
    }

    // READ - Calcular média de um aluno
    @GetMapping("/mediaPorAluno/{id}")
    public ResponseEntity<?> calcularMedia(@PathVariable Long id) {
        try {
            Double media = notaService.calcularMedia(id);
            return ResponseEntity.ok(media);
        } catch (Exception e) {
            return ResponseEntity.status(404).body("Erro ao calcular média: " + e.getMessage());
        }
    }
}
