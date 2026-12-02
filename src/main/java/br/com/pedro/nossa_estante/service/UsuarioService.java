package br.com.pedro.nossa_estante.service;


import br.com.pedro.nossa_estante.exception.RecursoJaExisteException;
import br.com.pedro.nossa_estante.model.Usuario;
import br.com.pedro.nossa_estante.repository.UsuarioRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UsuarioService {
    private final UsuarioRepository repository;
    private final PasswordEncoder encoder;

    public UsuarioService(UsuarioRepository repository, PasswordEncoder encoder) {
        this.repository = repository;
        this.encoder = encoder;
    }
    public Usuario criarUsuario(String nome, String email, String senha){
        if(repository.findByEmail(email).isPresent())
            throw new RecursoJaExisteException("Email já cadastrado");
        String senhaHash = encoder.encode(senha);;
        Usuario usuario = new Usuario(nome, email, senhaHash);
        return repository.save(usuario);
    }
}
