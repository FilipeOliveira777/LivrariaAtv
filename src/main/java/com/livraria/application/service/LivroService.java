package com.livraria.application.service;

import com.livraria.domain.model.Livro;
import com.livraria.domain.repository.LivroRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;


@Service
public class LivroService {

    private final LivroRepository livroRepository;

    public LivroService(LivroRepository livroRepository) {
        this.livroRepository = livroRepository;
    }

    /**
     * RF01 - Cadastrar Livro
     * Regra de controle: ISBN deve ser único
     */
    @Transactional
    public Livro cadastrarLivro(Livro livro) {
        // Validação de negócio: ISBN deve ser único
        if (livroRepository.existsByIsbn(livro.getIsbn())) {
            throw new IllegalArgumentException("ISBN já cadastrado: " + livro.getIsbn());
        }
        return livroRepository.save(livro);
    }

    /**
     * RF02 - Listar todos os livros
     */
    public List<Livro> listarTodos() {
        return livroRepository.findAll();
    }

    /**
     * RF02 - Buscar livro por ID
     */
    public Optional<Livro> buscarPorId(Long id) {
        return livroRepository.findById(id);
    }

    /**
     * RF02 - Buscar livro por ISBN
     */
    public Optional<Livro> buscarPorIsbn(String isbn) {
        return livroRepository.findByIsbn(isbn);
    }

    /**
     * RF03 - Atualizar Livro
     * Regra de controle: Não deve permitir alterar ISBN para um já existente
     */
    @Transactional
    public Livro atualizarLivro(Long id, Livro livroAtualizado) {
        // Validação: livro deve existir
        Livro livroExistente = livroRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Livro não encontrado com ID: " + id));

        // Regra de negócio: Não permitir alterar ISBN para um já existente
        if (!livroExistente.getIsbn().equals(livroAtualizado.getIsbn())) {
            if (livroRepository.existsByIsbnAndIdNot(livroAtualizado.getIsbn(), id)) {
                throw new IllegalArgumentException("ISBN já cadastrado para outro livro: " + livroAtualizado.getIsbn());
            }
        }

        // Atualizar campos
        livroExistente.setTitulo(livroAtualizado.getTitulo());
        livroExistente.setAutor(livroAtualizado.getAutor());
        livroExistente.setIsbn(livroAtualizado.getIsbn());
        livroExistente.setAnoPublicacao(livroAtualizado.getAnoPublicacao());
        livroExistente.setQuantidadeEstoque(livroAtualizado.getQuantidadeEstoque());

        return livroRepository.save(livroExistente);
    }

    /**
     * RF04 - Remover Livro
     * Regra de controle: Validar se o livro existe antes de remover
     */
    @Transactional
    public void removerLivro(Long id) {
        // Validação: livro deve existir
        if (!livroRepository.existsById(id)) {
            throw new IllegalArgumentException("Livro não encontrado com ID: " + id);
        }
        livroRepository.deleteById(id);
    }
}

