package com.livraria.infrastructure.repository;

import com.livraria.domain.model.Livro;
import com.livraria.domain.repository.LivroRepository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * Interface Spring Data JPA para acesso ao banco de dados.
 * Esta é a implementação técnica do repositório na camada de infraestrutura.
 */
@Repository
interface SpringDataLivroRepository extends JpaRepository<Livro, Long> {
    Optional<Livro> findByIsbn(String isbn);
    boolean existsByIsbn(String isbn);
    boolean existsByIsbnAndIdNot(String isbn, Long id);
}

/**
 * Implementação do repositório de Livro na camada de infraestrutura.
 * Resolve o acesso ao banco de dados diretamente através da infraestrutura.
 */
@Repository
public class JpaLivroRepository implements LivroRepository {

    private final SpringDataLivroRepository springDataLivroRepository;

    public JpaLivroRepository(SpringDataLivroRepository springDataLivroRepository) {
        this.springDataLivroRepository = springDataLivroRepository;
    }

    @Override
    public Livro save(Livro livro) {
        return springDataLivroRepository.save(livro);
    }

    @Override
    public Optional<Livro> findById(Long id) {
        return springDataLivroRepository.findById(id);
    }

    @Override
    public Optional<Livro> findByIsbn(String isbn) {
        return springDataLivroRepository.findByIsbn(isbn);
    }

    @Override
    public java.util.List<Livro> findAll() {
        return springDataLivroRepository.findAll();
    }

    @Override
    public boolean existsByIsbn(String isbn) {
        return springDataLivroRepository.existsByIsbn(isbn);
    }

    @Override
    public boolean existsByIsbnAndIdNot(String isbn, Long id) {
        return springDataLivroRepository.existsByIsbnAndIdNot(isbn, id);
    }

    @Override
    public void deleteById(Long id) {
        springDataLivroRepository.deleteById(id);
    }

    @Override
    public boolean existsById(Long id) {
        return springDataLivroRepository.existsById(id);
    }
}



