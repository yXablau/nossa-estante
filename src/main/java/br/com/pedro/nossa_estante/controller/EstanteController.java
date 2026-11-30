package br.com.pedro.nossa_estante.controller;


import br.com.pedro.nossa_estante.dto.EstanteRequest;
import br.com.pedro.nossa_estante.model.Estante;
import br.com.pedro.nossa_estante.service.EstanteService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController@RequestMapping("/api/estantes")
public class EstanteController {
    private final EstanteService service;

    public EstanteController(EstanteService service) {
        this.service = service;
    }
    @PostMapping
    public ResponseEntity<Estante> criarEstante(
            @RequestBody EstanteRequest request) {

        Estante estante = service.criarEstante(
                request.getNome(),
                request.getCodigoConvite()
        );

        return ResponseEntity.status(HttpStatus.CREATED).body(estante);
    }
    @GetMapping
    public List<Estante> listarEstantes(){
        return service.listarTodasEstantes();
    }
    @GetMapping("/{codigoConvite}")
    public Estante listarPorConvite(@PathVariable String codigoConvite){
        return service.buscarPorCodigoConvite(codigoConvite);
    }
}
