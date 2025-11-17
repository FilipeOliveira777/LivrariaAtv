package com.livraria.application.service;

import com.livraria.domain.model.Livro;
import com.livraria.domain.repository.LivroRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

/**
 * Testes unitários para LivroService.
 * Testa todas as operações CRUD da camada de aplicação.
 */
@ExtendWith(MockitoExtension.class)
class LivroServiceTest {

    @Mock
    private LivroRepository livroRepository;

    @InjectMocks
    private LivroService livroService;

    private Livro livro;

    @BeforeEach
    void setUp() {
        livro = new Livro();
        livro.setId(1L);
        livro.setTitulo("Dom Casmurro");
        livro.setAutor("Machado de Assis");
        livro.setIsbn("9788535911234");
        livro.setAnoPublicacao(1899);
        livro.setQuantidadeEstoque(10);
    }

    @Test
    @DisplayName("RF01 - Deve cadastrar um novo livro com sucesso")
    void deveCadastrarLivroComSucesso() {
        // Arrange
        when(livroRepository.existsByIsbn(anyString())).thenReturn(false);
        when(livroRepository.save(any(Livro.class))).thenReturn(livro);

        // Act
        Livro resultado = livroService.cadastrarLivro(livro);

        // Assert
        assertNotNull(resultado);
        assertEquals(livro.getId(), resultado.getId());
        assertEquals(livro.getTitulo(), resultado.getTitulo());
        assertEquals(livro.getIsbn(), resultado.getIsbn());
        verify(livroRepository, times(1)).existsByIsbn(livro.getIsbn());
        verify(livroRepository, times(1)).save(livro);
    }

    @Test
    @DisplayName("RF01 - Deve lançar exceção ao cadastrar livro com ISBN duplicado")
    void deveLancarExcecaoAoCadastrarLivroComIsbnDuplicado() {
        // Arrange
        when(livroRepository.existsByIsbn(anyString())).thenReturn(true);

        // Act & Assert
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            livroService.cadastrarLivro(livro);
        });

        assertEquals("ISBN já cadastrado: " + livro.getIsbn(), exception.getMessage());
        verify(livroRepository, times(1)).existsByIsbn(livro.getIsbn());
        verify(livroRepository, never()).save(any(Livro.class));
    }

    @Test
    @DisplayName("RF02 - Deve listar todos os livros")
    void deveListarTodosOsLivros() {
        // Arrange
        Livro livro2 = new Livro();
        livro2.setId(2L);
        livro2.setTitulo("O Cortiço");
        livro2.setAutor("Aluísio Azevedo");
        livro2.setIsbn("9788535911235");
        livro2.setAnoPublicacao(1890);
        livro2.setQuantidadeEstoque(5);

        List<Livro> livros = Arrays.asList(livro, livro2);
        when(livroRepository.findAll()).thenReturn(livros);

        // Act
        List<Livro> resultado = livroService.listarTodos();

        // Assert
        assertNotNull(resultado);
        assertEquals(2, resultado.size());
        verify(livroRepository, times(1)).findAll();
    }

    @Test
    @DisplayName("RF02 - Deve buscar livro por ID com sucesso")
    void deveBuscarLivroPorIdComSucesso() {
        // Arrange
        when(livroRepository.findById(1L)).thenReturn(Optional.of(livro));

        // Act
        Optional<Livro> resultado = livroService.buscarPorId(1L);

        // Assert
        assertTrue(resultado.isPresent());
        assertEquals(livro.getId(), resultado.get().getId());
        assertEquals(livro.getTitulo(), resultado.get().getTitulo());
        verify(livroRepository, times(1)).findById(1L);
    }

    @Test
    @DisplayName("RF02 - Deve retornar Optional vazio ao buscar livro inexistente por ID")
    void deveRetornarOptionalVazioAoBuscarLivroInexistentePorId() {
        // Arrange
        when(livroRepository.findById(anyLong())).thenReturn(Optional.empty());

        // Act
        Optional<Livro> resultado = livroService.buscarPorId(999L);

        // Assert
        assertFalse(resultado.isPresent());
        verify(livroRepository, times(1)).findById(999L);
    }

    @Test
    @DisplayName("RF02 - Deve buscar livro por ISBN com sucesso")
    void deveBuscarLivroPorIsbnComSucesso() {
        // Arrange
        when(livroRepository.findByIsbn("9788535911234")).thenReturn(Optional.of(livro));

        // Act
        Optional<Livro> resultado = livroService.buscarPorIsbn("9788535911234");

        // Assert
        assertTrue(resultado.isPresent());
        assertEquals(livro.getIsbn(), resultado.get().getIsbn());
        verify(livroRepository, times(1)).findByIsbn("9788535911234");
    }

    @Test
    @DisplayName("RF02 - Deve retornar Optional vazio ao buscar livro inexistente por ISBN")
    void deveRetornarOptionalVazioAoBuscarLivroInexistentePorIsbn() {
        // Arrange
        when(livroRepository.findByIsbn(anyString())).thenReturn(Optional.empty());

        // Act
        Optional<Livro> resultado = livroService.buscarPorIsbn("9999999999999");

        // Assert
        assertFalse(resultado.isPresent());
        verify(livroRepository, times(1)).findByIsbn("9999999999999");
    }

    @Test
    @DisplayName("RF03 - Deve atualizar livro com sucesso")
    void deveAtualizarLivroComSucesso() {
        // Arrange
        Livro livroAtualizado = new Livro();
        livroAtualizado.setTitulo("Dom Casmurro - Edição Especial");
        livroAtualizado.setAutor("Machado de Assis");
        livroAtualizado.setIsbn("9788535911234");
        livroAtualizado.setAnoPublicacao(1899);
        livroAtualizado.setQuantidadeEstoque(15);

        lenient().when(livroRepository.findById(1L)).thenReturn(Optional.of(livro));
        lenient().when(livroRepository.existsByIsbnAndIdNot(anyString(), anyLong())).thenReturn(false);
        lenient().when(livroRepository.save(any(Livro.class))).thenAnswer(invocation -> invocation.getArgument(0));

        // Act
        Livro resultado = livroService.atualizarLivro(1L, livroAtualizado);

        // Assert
        assertNotNull(resultado);
        assertEquals("Dom Casmurro - Edição Especial", resultado.getTitulo());
        assertEquals(15, resultado.getQuantidadeEstoque());
        verify(livroRepository, times(1)).findById(1L);
        verify(livroRepository, times(1)).save(any(Livro.class));
    }

    @Test
    @DisplayName("RF03 - Deve lançar exceção ao atualizar livro inexistente")
    void deveLancarExcecaoAoAtualizarLivroInexistente() {
        // Arrange
        Livro livroAtualizado = new Livro();
        livroAtualizado.setTitulo("Novo Título");
        livroAtualizado.setIsbn("9788535911234");

        when(livroRepository.findById(999L)).thenReturn(Optional.empty());

        // Act & Assert
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            livroService.atualizarLivro(999L, livroAtualizado);
        });

        assertEquals("Livro não encontrado com ID: 999", exception.getMessage());
        verify(livroRepository, times(1)).findById(999L);
        verify(livroRepository, never()).save(any(Livro.class));
    }

    @Test
    @DisplayName("RF03 - Deve lançar exceção ao atualizar ISBN para um já existente")
    void deveLancarExcecaoAoAtualizarIsbnParaUmJaExistente() {
        // Arrange
        Livro livroAtualizado = new Livro();
        livroAtualizado.setTitulo("Novo Título");
        livroAtualizado.setIsbn("9788535919999"); // ISBN diferente

        when(livroRepository.findById(1L)).thenReturn(Optional.of(livro));
        when(livroRepository.existsByIsbnAndIdNot("9788535919999", 1L)).thenReturn(true);

        // Act & Assert
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            livroService.atualizarLivro(1L, livroAtualizado);
        });

        assertEquals("ISBN já cadastrado para outro livro: 9788535919999", exception.getMessage());
        verify(livroRepository, times(1)).findById(1L);
        verify(livroRepository, times(1)).existsByIsbnAndIdNot("9788535919999", 1L);
        verify(livroRepository, never()).save(any(Livro.class));
    }

    @Test
    @DisplayName("RF04 - Deve remover livro com sucesso")
    void deveRemoverLivroComSucesso() {
        // Arrange
        when(livroRepository.existsById(1L)).thenReturn(true);
        doNothing().when(livroRepository).deleteById(1L);

        // Act
        livroService.removerLivro(1L);

        // Assert
        verify(livroRepository, times(1)).existsById(1L);
        verify(livroRepository, times(1)).deleteById(1L);
    }

    @Test
    @DisplayName("RF04 - Deve lançar exceção ao remover livro inexistente")
    void deveLancarExcecaoAoRemoverLivroInexistente() {
        // Arrange
        when(livroRepository.existsById(999L)).thenReturn(false);

        // Act & Assert
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            livroService.removerLivro(999L);
        });

        assertEquals("Livro não encontrado com ID: 999", exception.getMessage());
        verify(livroRepository, times(1)).existsById(999L);
        verify(livroRepository, never()).deleteById(anyLong());
    }
}

