
package br.com.pedro.nossa_estante.controller;

import br.com.pedro.nossa_estante.exception.GlobalExceptionHandler;
import br.com.pedro.nossa_estante.exception.RecursoJaExisteException;
import br.com.pedro.nossa_estante.model.Estante;
import br.com.pedro.nossa_estante.model.MembroEstante;
import br.com.pedro.nossa_estante.model.Usuario;
import br.com.pedro.nossa_estante.service.MembroEstanteService;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@ExtendWith(MockitoExtension.class)
class MembroEstanteControllerTest {

    @Mock
    private MembroEstanteService service;

    @InjectMocks
    private MembroEstanteController controller;

    private MockMvc mockMvc;

    @BeforeEach
    void configurar() {
        mockMvc = MockMvcBuilders.standaloneSetup(controller)
                .setControllerAdvice(new GlobalExceptionHandler())
                .build();
    }

    @Test
    void entrarNaEstanteRetorna201() throws Exception {
        Usuario usuario = new Usuario(
                "Pedro", "pedro@email.com", "hash_simulado"
        );

        Estante estante = new Estante(
                "Nossa Estante", "ABC123"
        );

        MembroEstante membro = new MembroEstante(usuario, estante);

        when(service.entrarNaEstante(1L, "ABC123"))
                .thenReturn(membro);

        mockMvc.perform(post("/api/estantes/ABC123/membros/1"))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.usuario").value("Pedro"))
                .andExpect(jsonPath("$.estante").value("Nossa Estante"));

        verify(service).entrarNaEstante(1L, "ABC123");
    }

    @Test
    void usuarioNaoEncontradoRetorna404() throws Exception {
        when(service.entrarNaEstante(99L, "ABC123"))
                .thenThrow(new IllegalArgumentException("Usuário não encontrado"));

        mockMvc.perform(post("/api/estantes/ABC123/membros/99"))
                .andExpect(status().isNotFound())
                .andExpect(content().string("Usuário não encontrado"));
    }

    @Test
    void estanteNaoEncontradaRetorna404() throws Exception {
        when(service.entrarNaEstante(1L, "INVALIDO"))
                .thenThrow(new IllegalArgumentException("Estante não encontrada"));

        mockMvc.perform(post("/api/estantes/INVALIDO/membros/1"))
                .andExpect(status().isNotFound())
                .andExpect(content().string("Estante não encontrada"));
    }

    @Test
    void usuarioJaParticipaRetorna409() throws Exception {
        when(service.entrarNaEstante(1L, "ABC123"))
                .thenThrow(new RecursoJaExisteException(
                        "Usuário já participa desta estante"
                ));

        mockMvc.perform(post("/api/estantes/ABC123/membros/1"))
                .andExpect(status().isConflict())
                .andExpect(content().string(
                        "Usuário já participa desta estante"
                ));
    }
}
