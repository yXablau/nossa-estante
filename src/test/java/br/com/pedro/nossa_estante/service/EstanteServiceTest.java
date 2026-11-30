package br.com.pedro.nossa_estante.service;

import br.com.pedro.nossa_estante.model.Estante;
import br.com.pedro.nossa_estante.repository.EstanteRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class EstanteServiceTest {
    @Mock
    private EstanteRepository repository;
    @InjectMocks
    private EstanteService teste;


    @Test
    void testeEstanteIgual(){
        when(repository.findByCodigoConvite("primeiro_convite"))
                .thenReturn(Optional.of(
                        new Estante("primeira_estante", "primeiro_convite")
                ));
        assertThrows(
                IllegalArgumentException.class,()->teste.criarEstante("primeira_estante", "primeiro_convite")
        );

    }
    @Test
    void testeCriarEstante() {
        when(repository.findByCodigoConvite("novo_convite"))
                .thenReturn(Optional.empty());
        when(repository.save(any(Estante.class)))
                .thenAnswer(invocacao -> invocacao.getArgument(0));
        Estante estante = teste.criarEstante(
                "Minha estante", "novo_convite"
        );

        verify(repository).save(estante);
    }
    @Test
    void testeRetornaEstantePorConvite(){
        when(repository.findByCodigoConvite("ConviteValido"))
                .thenReturn(Optional.of(
                        new Estante("Estante", "ConviteValido")
                ));

        Estante resultado = teste.buscarPorCodigoConvite("ConviteValido");

        assertEquals("Estante", resultado.getNome());
    }
    @Test
    void testeExcecaoAoBuscarEstante() {
        when(repository.findByCodigoConvite("ConviteInvalido"))
                .thenReturn(Optional.empty());

        assertThrows(
                IllegalArgumentException.class,
                () -> teste.buscarPorCodigoConvite("ConviteInvalido")
        );
    }
    @Test
    void testelistarTodas() {
        List<Estante> estantes = List.of(
                new Estante("primeira_estante", "primeiro_convite"),
                new Estante("segunda_estante", "segundo_convite")
        );
        when(repository.findAll())
                .thenReturn(estantes);
        List<Estante> resultado = teste.listarTodasEstantes();
        assertEquals(2, resultado.size());
        assertEquals("primeira_estante", resultado.get(0).getNome());
        assertEquals("segunda_estante", resultado.get(1).getNome());
    }
}
