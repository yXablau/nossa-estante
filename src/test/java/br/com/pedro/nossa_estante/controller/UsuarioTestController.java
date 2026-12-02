
package br.com.pedro.nossa_estante.controller;

import br.com.pedro.nossa_estante.exception.GlobalExceptionHandler;
import br.com.pedro.nossa_estante.exception.RecursoJaExisteException;
import br.com.pedro.nossa_estante.model.Usuario;
import br.com.pedro.nossa_estante.service.UsuarioService;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.validation.beanvalidation.LocalValidatorFactoryBean;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@ExtendWith(MockitoExtension.class)
class UsuarioControllerTest {

    @Mock
    private UsuarioService service;

    @InjectMocks
    private UsuarioController controller;

    private MockMvc mockMvc;

    @BeforeEach
    void configurar() throws Exception {
        LocalValidatorFactoryBean validator = new LocalValidatorFactoryBean();
        validator.afterPropertiesSet();

        mockMvc = MockMvcBuilders.standaloneSetup(controller)
                .setControllerAdvice(new GlobalExceptionHandler())
                .setValidator(validator)
                .build();
    }

    @Test
    void testeCadastroUsuarioRetorna201() throws Exception {

        Usuario usuario = new Usuario(
                "Pedro",
                "pedro@email.com",
                "hash_simulado"
        );

        when(service.criarUsuario(
                "Pedro",
                "pedro@email.com",
                "senha123"
        )).thenReturn(usuario);

        mockMvc.perform(post("/api/usuarios")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                    "nome": "Pedro",
                                    "email": "pedro@email.com",
                                    "senha": "senha123"
                                }
                                """))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.nome").value("Pedro"))
                .andExpect(jsonPath("$.email").value("pedro@email.com"))
                .andExpect(jsonPath("$.senha").doesNotExist());

        verify(service).criarUsuario(
                "Pedro",
                "pedro@email.com",
                "senha123"
        );
    }

    @Test
    void testeCadastroInvalidoRetorna400() throws Exception {

        mockMvc.perform(post("/api/usuarios")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                    "nome": "",
                                    "email": "pedro.com",
                                    "senha": "123"
                                }
                                """))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.nome").exists())
                .andExpect(jsonPath("$.email").exists())
                .andExpect(jsonPath("$.senha").exists());

        verifyNoInteractions(service);
    }

    @Test
    void testeEmailDuplicadoRetorna409() throws Exception {

        when(service.criarUsuario(
                "Pedro",
                "pedro@email.com",
                "senha123"
        )).thenThrow(new RecursoJaExisteException("Email já cadastrado"));

        mockMvc.perform(post("/api/usuarios")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                    "nome": "Pedro",
                                    "email": "pedro@email.com",
                                    "senha": "senha123"
                                }
                                """))
                .andExpect(status().isConflict())
                .andExpect(content().string("Email já cadastrado"));
    }
}
