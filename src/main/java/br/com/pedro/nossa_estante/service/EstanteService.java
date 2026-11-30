package br.com.pedro.nossa_estante.service;


import br.com.pedro.nossa_estante.model.Estante;
import br.com.pedro.nossa_estante.repository.EstanteRepository;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class EstanteService {
    private final EstanteRepository repository;
    public EstanteService(EstanteRepository repository){
        this.repository = repository;
    }
    public Estante criarEstante(String nome, String codigoConvite){
        if (repository.findByCodigoConvite(codigoConvite).isPresent()) {
            throw new IllegalArgumentException("Código de convite já está em uso!");
        }
        Estante estante = new Estante(nome, codigoConvite);
        return repository.save(estante);
    }
    public Estante buscarPorCodigoConvite(String codigoConvite){
        return repository.findByCodigoConvite(codigoConvite)
                .orElseThrow(() -> new IllegalArgumentException("Código de convite não existe"));
    }
    public List<Estante> listarTodasEstantes(){
        return repository.findAll();
    }

}
