package br.com.pedro.nossa_estante.dto;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.ValidatorFactory;
import org.junit.jupiter.api.BeforeEach;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

public class UsuarioRequestTest {
    private Validator validator;

    @BeforeEach
    void configurar() {
        ValidatorFactory factory = Validation.buildDefaultValidatorFactory();
        validator = factory.getValidator();
    }
    @Test
    void testeUsuarioRequestValido(){
        UsuarioRequest usuario = new UsuarioRequest("teste", "teste@gmail.com", "teste123");
        Set<ConstraintViolation<UsuarioRequest>> erros =
                validator.validate(usuario);

        assertTrue(erros.isEmpty());
    }
    @Test
    void testeUsuarioRequestInvalido(){
        UsuarioRequest usuario = new UsuarioRequest("","","");
        Set<ConstraintViolation<UsuarioRequest>> erros = validator.validate(usuario);
        assertFalse(erros.isEmpty());
        assertEquals(4, erros.size());
    }
}
