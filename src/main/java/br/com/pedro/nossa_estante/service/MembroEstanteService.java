package br.com.pedro.nossa_estante.service;

import br.com.pedro.nossa_estante.exception.RecursoJaExisteException;
import br.com.pedro.nossa_estante.model.Estante;
import br.com.pedro.nossa_estante.model.MembroEstante;
import br.com.pedro.nossa_estante.model.Usuario;
import br.com.pedro.nossa_estante.repository.EstanteRepository;
import br.com.pedro.nossa_estante.repository.MembroEstanteRepository;
import br.com.pedro.nossa_estante.repository.UsuarioRepository;
import org.springframework.stereotype.Service;

@Service
public class MembroEstanteService {
    private final EstanteRepository estanteRepo;
    private final UsuarioRepository usuarioRepo;
    private final MembroEstanteRepository membroEstanteRepo;

    public MembroEstanteService(EstanteRepository estanteRepo, UsuarioRepository usuarioRepo, MembroEstanteRepository membroEstanteRepo) {
        this.estanteRepo = estanteRepo;
        this.usuarioRepo = usuarioRepo;
        this.membroEstanteRepo = membroEstanteRepo;
    }

    public MembroEstante entrarNaEstante(Long usuarioId, String codigoConvite){
        Usuario usuario = usuarioRepo.findById(usuarioId)
                .orElseThrow(() -> new IllegalArgumentException("Usuário não encontrado"));
        Estante estante = estanteRepo.findByCodigoConvite(codigoConvite)
                .orElseThrow(() -> new IllegalArgumentException("Estante não encontrada"));
        if(membroEstanteRepo.existsByUsuarioIdAndEstanteId(usuario.getId(), estante.getId())){
            throw new RecursoJaExisteException("Usuário já existe na Estante");
        }
        MembroEstante membro = new MembroEstante(usuario, estante);

        return membroEstanteRepo.save(membro);
    }
}
