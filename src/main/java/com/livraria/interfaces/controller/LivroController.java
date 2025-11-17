package com.livraria.interfaces.controller;

import com.livraria.application.service.LivroService;
import com.livraria.domain.model.Livro;
import com.livraria.interfaces.dto.LivroRequest;
import com.livraria.interfaces.dto.LivroResponse;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;


/**
 * Controller REST na camada de interface.
 * Prepara e resolve a API, recebendo requisições HTTP e retornando respostas.
 */
@RestController
@RequestMapping("/api/livros")
public class LivroController {

    private final LivroService livroService;

    public LivroController(LivroService livroService) {
        this.livroService = livroService;
    }

    /**
     * RF01 - Cadastrar Livro
     * POST /api/livros
     */
    @PostMapping
    public ResponseEntity<LivroResponse> cadastrarLivro(@Valid @RequestBody LivroRequest request) {
        try {
            Livro livro = livroService.cadastrarLivro(converterParaLivro(request));
            return ResponseEntity.status(HttpStatus.CREATED).body(converterParaResponse(livro));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    /**
     * RF02 - Listar todos os livros
     * GET /api/livros
     */
    @GetMapping
    public ResponseEntity<List<LivroResponse>> listarLivros() {
        List<LivroResponse> livros = livroService.listarTodos().stream()
                .map(this::converterParaResponse)
                .collect(Collectors.toList());
        return ResponseEntity.ok(livros);
    }

    /**
     * RF02 - Buscar livro por ID
     * GET /api/livros/{id}
     */
    @GetMapping("/{id}")
    public ResponseEntity<LivroResponse> buscarPorId(@PathVariable Long id) {
        return livroService.buscarPorId(id)
                .map(livro -> ResponseEntity.ok(converterParaResponse(livro)))
                .orElse(ResponseEntity.notFound().build());
    }

    /**
     * RF02 - Buscar livro por ISBN
     * GET /api/livros/isbn/{isbn}
     */
    @GetMapping("/isbn/{isbn}")
    public ResponseEntity<LivroResponse> buscarPorIsbn(@PathVariable String isbn) {
        return livroService.buscarPorIsbn(isbn)
                .map(livro -> ResponseEntity.ok(converterParaResponse(livro)))
                .orElse(ResponseEntity.notFound().build());
    }

    /**
     * RF03 - Atualizar Livro
     * PUT /api/livros/{id}
     */
    @PutMapping("/{id}")
    public ResponseEntity<LivroResponse> atualizarLivro(
            @PathVariable Long id,
            @Valid @RequestBody LivroRequest request) {
        try {
            Livro livro = livroService.atualizarLivro(id, converterParaLivro(request));
            return ResponseEntity.ok(converterParaResponse(livro));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    /**
     * RF04 - Remover Livro
     * DELETE /api/livros/{id}
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> removerLivro(@PathVariable Long id) {
        try {
            livroService.removerLivro(id);
            return ResponseEntity.noContent().build();
        } catch (IllegalArgumentException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // Métodos auxiliares para conversão
    private Livro converterParaLivro(LivroRequest request) {
        Livro livro = new Livro();
        livro.setTitulo(request.getTitulo());
        livro.setAutor(request.getAutor());
        livro.setIsbn(request.getIsbn());
        livro.setAnoPublicacao(request.getAnoPublicacao());
        livro.setQuantidadeEstoque(request.getQuantidadeEstoque());
        return livro;
    }

    private LivroResponse converterParaResponse(Livro livro) {
        return new LivroResponse(
                livro.getId(),
                livro.getTitulo(),
                livro.getAutor(),
                livro.getIsbn(),
                livro.getAnoPublicacao(),
                livro.getQuantidadeEstoque()
        );
    }
}

