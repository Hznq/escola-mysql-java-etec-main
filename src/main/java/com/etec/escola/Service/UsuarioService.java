package com.etec.escola.Service;
import com.etec.escola.Interface.AuthUsuarioRepository;
import com.etec.escola.Models.Usuario;
import org.springframework.stereotype.Service;



@Service
public class UsuarioService {
    private final AuthUsuarioRepository usuarioRepository;

    public UsuarioService(AuthUsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    public Usuario fazerLogin(String username, String senha){
        return usuarioRepository.findByUsernameAndSenha(username, senha). orElse (null);
    }

    public Usuario CadastrarNovoUsuario(Usuario user){
        return usuarioRepository.save(user);
    }
}

