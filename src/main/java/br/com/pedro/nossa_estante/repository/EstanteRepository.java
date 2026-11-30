package br.com.pedro.nossa_estante.repository;

import br.com.pedro.nossa_estante.model.Estante;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface EstanteRepository extends JpaRepository<Estante, Long> {
    Optional<Estante> findByCodigoConvite(String codigoConvite);
    Optional<Estante> existsByCodigoConvite(String codigoConvite);
}
