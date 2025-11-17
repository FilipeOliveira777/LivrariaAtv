package com.livraria.interfaces.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.livraria.application.service.LivroService;
import com.livraria.domain.model.Livro;
import com.livraria.interfaces.dto.LivroRequest;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;

import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

/**
 * Testes unitários para LivroController.
 * Testa os endpoints REST da camada de interface.
 */
@WebMvcTest(LivroController.class)
class LivroControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    public LivroService livroService;

    @Autowired
    private ObjectMapper objectMapper;

    private Livro livro;
    private LivroRequest livroRequest;

    @BeforeEach
    void setUp() {
        livro = new Livro();
        livro.setId(1L);
        livro.setTitulo("Dom Casmurro");
        livro.setAutor("Machado de Assis");
        livro.setIsbn("9788535911234");
        livro.setAnoPublicacao(1899);
        livro.setQuantidadeEstoque(10);

        livroRequest = new LivroRequest();
        livroRequest.setTitulo("Dom Casmurro");
        livroRequest.setAutor("Machado de Assis");
        livroRequest.setIsbn("9788535911234");
        livroRequest.setAnoPublicacao(1899);
        livroRequest.setQuantidadeEstoque(10);
    }

    @Test
    @DisplayName("RF01 - POST /api/livros - Deve cadastrar livro com sucesso")
    void deveCadastrarLivroComSucesso() throws Exception {
        // Arrange
        when(livroService.cadastrarLivro(any(Livro.class))).thenReturn(livro);

        // Act & Assert
        mockMvc.perform(post("/api/livros")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(livroRequest)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1L))
                .andExpect(jsonPath("$.titulo").value("Dom Casmurro"))
                .andExpect(jsonPath("$.isbn").value("9788535911234"));

        verify(livroService, times(1)).cadastrarLivro(any(Livro.class));
    }

    @Test
    @DisplayName("RF02 - GET /api/livros - Deve listar todos os livros")
    void deveListarTodosOsLivros() throws Exception {
        // Arrange
        Livro livro2 = new Livro();
        livro2.setId(2L);
        livro2.setTitulo("O Cortiço");
        livro2.setAutor("Aluísio Azevedo");
        livro2.setIsbn("9788535911235");
        livro2.setAnoPublicacao(1890);
        livro2.setQuantidadeEstoque(5);

        List<Livro> livros = Arrays.asList(livro, livro2);
        when(livroService.listarTodos()).thenReturn(livros);

        // Act & Assert
        mockMvc.perform(get("/api/livros"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2))
                .andExpect(jsonPath("$[0].titulo").value("Dom Casmurro"))
                .andExpect(jsonPath("$[1].titulo").value("O Cortiço"));

        verify(livroService, times(1)).listarTodos();
    }

    @Test
    @DisplayName("RF02 - GET /api/livros/{id} - Deve buscar livro por ID com sucesso")
    void deveBuscarLivroPorIdComSucesso() throws Exception {
        // Arrange
        when(livroService.buscarPorId(1L)).thenReturn(Optional.of(livro));

        // Act & Assert
        mockMvc.perform(get("/api/livros/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1L))
                .andExpect(jsonPath("$.titulo").value("Dom Casmurro"))
                .andExpect(jsonPath("$.isbn").value("9788535911234"));

        verify(livroService, times(1)).buscarPorId(1L);
    }

    @Test
    @DisplayName("RF02 - GET /api/livros/{id} - Deve retornar 404 para livro inexistente")
    void deveRetornar404ParaLivroInexistente() throws Exception {
        // Arrange
        when(livroService.buscarPorId(999L)).thenReturn(Optional.empty());

        // Act & Assert
        mockMvc.perform(get("/api/livros/999"))
                .andExpect(status().isNotFound());

        verify(livroService, times(1)).buscarPorId(999L);
    }

    @Test
    @DisplayName("RF02 - GET /api/livros/isbn/{isbn} - Deve buscar livro por ISBN com sucesso")
    void deveBuscarLivroPorIsbnComSucesso() throws Exception {
        // Arrange
        when(livroService.buscarPorIsbn("9788535911234")).thenReturn(Optional.of(livro));

        // Act & Assert
        mockMvc.perform(get("/api/livros/isbn/9788535911234"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.isbn").value("9788535911234"))
                .andExpect(jsonPath("$.titulo").value("Dom Casmurro"));

        verify(livroService, times(1)).buscarPorIsbn("9788535911234");
    }

    @Test
    @DisplayName("RF03 - PUT /api/livros/{id} - Deve atualizar livro com sucesso")
    void deveAtualizarLivroComSucesso() throws Exception {
        // Arrange
        livro.setTitulo("Dom Casmurro - Edição Especial");
        livro.setQuantidadeEstoque(15);
        when(livroService.atualizarLivro(anyLong(), any(Livro.class))).thenReturn(livro);

        livroRequest.setTitulo("Dom Casmurro - Edição Especial");
        livroRequest.setQuantidadeEstoque(15);

        // Act & Assert
        mockMvc.perform(put("/api/livros/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(livroRequest)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.titulo").value("Dom Casmurro - Edição Especial"))
                .andExpect(jsonPath("$.quantidadeEstoque").value(15));

        verify(livroService, times(1)).atualizarLivro(eq(1L), any(Livro.class));
    }

    @Test
    @DisplayName("RF04 - DELETE /api/livros/{id} - Deve remover livro com sucesso")
    void deveRemoverLivroComSucesso() throws Exception {
        // Arrange
        doNothing().when(livroService).removerLivro(1L);

        // Act & Assert
        mockMvc.perform(delete("/api/livros/1"))
                .andExpect(status().isNoContent());

        verify(livroService, times(1)).removerLivro(1L);
    }

    @Test
    @DisplayName("Deve validar campos obrigatórios na requisição")
    void deveValidarCamposObrigatorios() throws Exception {
        // Arrange
        LivroRequest requestInvalido = new LivroRequest();
        // Campos não preenchidos

        // Act & Assert
        mockMvc.perform(post("/api/livros")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(requestInvalido)))
                .andExpect(status().isBadRequest());

        verify(livroService, never()).cadastrarLivro(any(Livro.class));
    }
}

