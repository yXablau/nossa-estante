package br.com.pedro.nossa_estante.service;


import br.com.pedro.nossa_estante.exception.RecursoJaExisteException;
import br.com.pedro.nossa_estante.model.Usuario;
import br.com.pedro.nossa_estante.repository.UsuarioRepository;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class UsuarioServiceTest {
    @Mock
    private UsuarioRepository repository;
    @InjectMocks
    private UsuarioService teste;
    @Mock
    private PasswordEncoder encoder;
    @Test
    void testeCriaUsuarioCorreto() {
        when(repository.findByEmail("teste@gmail.com"))
                .thenReturn(Optional.empty());


        when(encoder.encode("senha123"))
                .thenReturn("hash_simulado");

        when(repository.save(any(Usuario.class)))
                .thenAnswer(invocacao -> invocacao.getArgument(0));

        Usuario user = teste.criarUsuario(
                "user",
                "teste@gmail.com",
                "senha123"
        );

        assertEquals("user", user.getNome());
        assertEquals("teste@gmail.com", user.getEmail());
        assertEquals("hash_simulado", user.getSenha());

        verify(repository).save(any(Usuario.class));
    }
    @Test
    void testeEmailIgual(){
        when(repository.findByEmail("teste@gmail.com")).thenReturn(Optional.of(new Usuario("Teste","teste@gmail.com","senha321")));

        assertThrows(RecursoJaExisteException.class, () ->
                teste.criarUsuario("Teste", "teste@gmail.com", "senha321")
        );
        verify(repository, never()).save(any(Usuario.class));
    }
}
