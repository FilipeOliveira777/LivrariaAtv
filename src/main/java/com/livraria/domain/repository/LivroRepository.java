package com.livraria.domain.repository;

import com.livraria.domain.model.Livro;

import java.util.List;
import java.util.Optional;

/**
 * Interface do repositório de Livro na camada de domínio.
 * Define os contratos de acesso aos dados sem especificar a implementação.
 */
public interface LivroRepository {

    /**
     * Salva um novo livro ou atualiza um existente.
     */
    Livro save(Livro livro);

    /**
     * Busca um livro pelo ID.
     */
    Optional<Livro> findById(Long id);

    /**
     * Busca um livro pelo ISBN.
     */
    Optional<Livro> findByIsbn(String isbn);

    /**
     * Lista todos os livros cadastrados.
     */
    List<Livro> findAll();

    /**
     * Verifica se existe um livro com o ISBN informado.
     */
    boolean existsByIsbn(String isbn);

    /**
     * Verifica se existe um livro com o ISBN informado, excluindo um ID específico.
     * Útil para validação na atualização.
     */
    boolean existsByIsbnAndIdNot(String isbn, Long id);

    /**
     * Remove um livro do catálogo.
     */
    void deleteById(Long id);

    /**
     * Verifica se um livro existe pelo ID.
     */
    boolean existsById(Long id);
}


