
package br.com.pedro.nossa_estante.exception;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.core.MethodParameter;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;

import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class GlobalExceptionHandlerTest {

    private GlobalExceptionHandler handler;

    @BeforeEach
    void configurar() {
        handler = new GlobalExceptionHandler();
    }

    @Test
    void testeEmailDuplicadoRetorna409() {
        RecursoJaExisteException ex =
                new RecursoJaExisteException("Email já cadastrado");

        ResponseEntity<String> resposta =
                handler.recursoJaExisteException(ex);

        assertEquals(HttpStatus.CONFLICT, resposta.getStatusCode());
        assertEquals("Email já cadastrado", resposta.getBody());
    }

    @Test
    void testeIllegalArgumentRetorna404() {
        IllegalArgumentException ex =
                new IllegalArgumentException("Código de convite não existe");

        ResponseEntity<String> resposta =
                handler.tratarErro(ex);

        assertEquals(HttpStatus.NOT_FOUND, resposta.getStatusCode());
        assertEquals("Código de convite não existe", resposta.getBody());
    }

    @Test
    void testeValidacaoRetorna400ComErrosDosCampos() {
        BindingResult bindingResult = mock(BindingResult.class);
        MethodParameter parameter = mock(MethodParameter.class);

        FieldError erroNome = new FieldError(
                "usuarioRequest",
                "nome",
                "O nome é obrigatório"
        );

        FieldError erroEmail = new FieldError(
                "usuarioRequest",
                "email",
                "Informe um e-mail válido"
        );

        FieldError erroSenha = new FieldError(
                "usuarioRequest",
                "senha",
                "A senha deve ter no mínimo 8 caracteres"
        );

        when(bindingResult.getFieldErrors())
                .thenReturn(List.of(erroNome, erroEmail, erroSenha));

        MethodArgumentNotValidException ex =
                new MethodArgumentNotValidException(parameter, bindingResult);

        ResponseEntity<Map<String, String>> resposta =
                handler.tratarValidacao(ex);

        assertEquals(HttpStatus.BAD_REQUEST, resposta.getStatusCode());

        Map<String, String> erros = resposta.getBody();

        assertNotNull(erros);
        assertEquals(3, erros.size());

        assertEquals("O nome é obrigatório", erros.get("nome"));
        assertEquals("Informe um e-mail válido", erros.get("email"));
        assertEquals(
                "A senha deve ter no mínimo 8 caracteres",
                erros.get("senha")
        );
    }
}
