package br.com.pedro.nossa_estante.controller;

import br.com.pedro.nossa_estante.dto.EstanteRequest;
import br.com.pedro.nossa_estante.dto.UsuarioRequest;
import br.com.pedro.nossa_estante.dto.UsuarioResponse;
import br.com.pedro.nossa_estante.model.Estante;
import br.com.pedro.nossa_estante.model.Usuario;
import br.com.pedro.nossa_estante.service.UsuarioService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/usuarios")
public class UsuarioController {
    private final UsuarioService service;

    public UsuarioController(UsuarioService service) {
        this.service = service;
    }
    @PostMapping
    public ResponseEntity<UsuarioResponse> criarUsuario(
            @Valid @RequestBody UsuarioRequest request) {

        Usuario usuario = service.criarUsuario(
                request.getNome(),
                request.getEmail(),
                request.getSenha()
        );

        return ResponseEntity.status(HttpStatus.CREATED).body(new UsuarioResponse(usuario.getId(),usuario.getNome(),usuario.getEmail()));
    }


}
