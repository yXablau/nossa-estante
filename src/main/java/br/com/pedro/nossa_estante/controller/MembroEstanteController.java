package br.com.pedro.nossa_estante.controller;


import br.com.pedro.nossa_estante.dto.MembroEstanteResponse;
import br.com.pedro.nossa_estante.model.MembroEstante;
import br.com.pedro.nossa_estante.service.MembroEstanteService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/estantes/{codigoConvite}/membros/{usuarioId}")
public class MembroEstanteController {
    private final MembroEstanteService service;

    public MembroEstanteController(MembroEstanteService service) {
        this.service = service;
    }
    @PostMapping
    public ResponseEntity<MembroEstanteResponse> entrarNaEstante(@PathVariable Long usuarioId,@PathVariable String codigoConvite){
        MembroEstante membro = service.entrarNaEstante(usuarioId, codigoConvite);

        return ResponseEntity.status(HttpStatus.CREATED).body(new MembroEstanteResponse(membro.getUsuario().getNome(), membro.getEstante().getNome()));
    }
}
