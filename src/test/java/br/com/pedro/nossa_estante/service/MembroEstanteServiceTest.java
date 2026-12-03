
package br.com.pedro.nossa_estante.service;

import br.com.pedro.nossa_estante.exception.RecursoJaExisteException;
import br.com.pedro.nossa_estante.model.Estante;
import br.com.pedro.nossa_estante.model.MembroEstante;
import br.com.pedro.nossa_estante.model.Usuario;
import br.com.pedro.nossa_estante.repository.EstanteRepository;
import br.com.pedro.nossa_estante.repository.MembroEstanteRepository;
import br.com.pedro.nossa_estante.repository.UsuarioRepository;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class MembroEstanteServiceTest {

    @Mock
    private UsuarioRepository usuarioRepo;

    @Mock
    private EstanteRepository estanteRepo;

    @Mock
    private MembroEstanteRepository membroEstanteRepo;

    @InjectMocks
    private MembroEstanteService service;

    @Test
    void usuarioNaoEncontradoLancaExcecao() {
        when(usuarioRepo.findById(1L))
                .thenReturn(Optional.empty());

        assertThrows(IllegalArgumentException.class,
                () -> service.entrarNaEstante(1L, "convite123"));

        verifyNoInteractions(estanteRepo, membroEstanteRepo);
    }

    @Test
    void estanteNaoEncontradaLancaExcecao() {
        Usuario usuario = mock(Usuario.class);

        when(usuarioRepo.findById(1L))
                .thenReturn(Optional.of(usuario));

        when(estanteRepo.findByCodigoConvite("convite123"))
                .thenReturn(Optional.empty());

        assertThrows(IllegalArgumentException.class,
                () -> service.entrarNaEstante(1L, "convite123"));

        verifyNoInteractions(membroEstanteRepo);
    }

    @Test
    void usuarioJaParticipaDaEstanteLancaExcecao() {
        Usuario usuario = mock(Usuario.class);
        Estante estante = mock(Estante.class);

        when(usuarioRepo.findById(1L))
                .thenReturn(Optional.of(usuario));

        when(estanteRepo.findByCodigoConvite("convite123"))
                .thenReturn(Optional.of(estante));

        when(usuario.getId()).thenReturn(1L);
        when(estante.getId()).thenReturn(2L);

        when(membroEstanteRepo.existsByUsuarioIdAndEstanteId(1L, 2L))
                .thenReturn(true);

        assertThrows(RecursoJaExisteException.class,
                () -> service.entrarNaEstante(1L, "convite123"));

        verify(membroEstanteRepo, never()).save(any(MembroEstante.class));
    }

    @Test
    void entradaValidaSalvaERetornaMembroEstante() {
        Usuario usuario = mock(Usuario.class);
        Estante estante = mock(Estante.class);

        when(usuarioRepo.findById(1L))
                .thenReturn(Optional.of(usuario));

        when(estanteRepo.findByCodigoConvite("convite123"))
                .thenReturn(Optional.of(estante));

        when(usuario.getId()).thenReturn(1L);
        when(estante.getId()).thenReturn(2L);

        when(membroEstanteRepo.existsByUsuarioIdAndEstanteId(1L, 2L))
                .thenReturn(false);

        when(membroEstanteRepo.save(any(MembroEstante.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        MembroEstante resultado = service.entrarNaEstante(1L, "convite123");

        assertNotNull(resultado);
        assertSame(usuario, resultado.getUsuario());
        assertSame(estante, resultado.getEstante());
        assertEquals(0, resultado.getXp());
        assertEquals(1, resultado.getNivel());

        verify(membroEstanteRepo).save(any(MembroEstante.class));
    }
}
