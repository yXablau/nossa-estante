
package br.com.pedro.nossa_estante.repository;

import br.com.pedro.nossa_estante.model.MembroEstante;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MembroEstanteRepository extends JpaRepository<MembroEstante, Long> {
    boolean existsByUsuarioIdAndEstanteId(Long usuarioId, Long estanteId);
}
