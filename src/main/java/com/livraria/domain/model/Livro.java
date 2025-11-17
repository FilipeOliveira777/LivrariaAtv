package com.livraria.domain.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

import java.util.Objects;

/**
 * Entidade de domínio que representa um Livro no sistema.
 * Contém as regras de negócio relacionadas ao modelo de dados.
 */
@Entity
@Table(name = "livros", uniqueConstraints = {
    @UniqueConstraint(columnNames = "isbn", name = "uk_livro_isbn")
})
public class Livro {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Título é obrigatório")
    @Size(min = 1, max = 255, message = "Título deve ter entre 1 e 255 caracteres")
    @Column(nullable = false, length = 255)
    private String titulo;

    @NotBlank(message = "Autor é obrigatório")
    @Size(min = 1, max = 255, message = "Autor deve ter entre 1 e 255 caracteres")
    @Column(nullable = false, length = 255)
    private String autor;

    @NotBlank(message = "ISBN é obrigatório")
    @Size(min = 10, max = 13, message = "ISBN deve ter entre 10 e 13 caracteres")
    @Column(nullable = false, unique = true, length = 13)
    private String isbn;

    @NotNull(message = "Ano de publicação é obrigatório")
    @Min(value = 1000, message = "Ano de publicação deve ser válido")
    @Max(value = 9999, message = "Ano de publicação deve ser válido")
    @Column(nullable = false)
    private Integer anoPublicacao;

    @NotNull(message = "Quantidade em estoque é obrigatória")
    @Min(value = 0, message = "Quantidade em estoque não pode ser negativa")
    @Column(nullable = false)
    private Integer quantidadeEstoque;

    // Construtores
    public Livro() {
    }

    public Livro(String titulo, String autor, String isbn, Integer anoPublicacao, Integer quantidadeEstoque) {
        this.titulo = titulo;
        this.autor = autor;
        this.isbn = isbn;
        this.anoPublicacao = anoPublicacao;
        this.quantidadeEstoque = quantidadeEstoque;
    }

    // Getters e Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public Integer getAnoPublicacao() {
        return anoPublicacao;
    }

    public void setAnoPublicacao(Integer anoPublicacao) {
        this.anoPublicacao = anoPublicacao;
    }

    public Integer getQuantidadeEstoque() {
        return quantidadeEstoque;
    }

    public void setQuantidadeEstoque(Integer quantidadeEstoque) {
        this.quantidadeEstoque = quantidadeEstoque;
    }

    // Regras de negócio
    /**
     * Valida se o livro pode ser atualizado com um novo ISBN.
     * Regra de negócio: ISBN deve ser único no sistema.
     */
    public boolean podeAtualizarIsbn(String novoIsbn) {
        return !this.isbn.equals(novoIsbn);
    }

    /**
     * Verifica se o livro tem estoque disponível.
     */
    public boolean temEstoque() {
        return quantidadeEstoque != null && quantidadeEstoque > 0;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Livro livro = (Livro) o;
        return Objects.equals(id, livro.id) && Objects.equals(isbn, livro.isbn);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, isbn);
    }

    @Override
    public String toString() {
        return "Livro{" +
                "id=" + id +
                ", titulo='" + titulo + '\'' +
                ", autor='" + autor + '\'' +
                ", isbn='" + isbn + '\'' +
                ", anoPublicacao=" + anoPublicacao +
                ", quantidadeEstoque=" + quantidadeEstoque +
                '}';
    }
}



