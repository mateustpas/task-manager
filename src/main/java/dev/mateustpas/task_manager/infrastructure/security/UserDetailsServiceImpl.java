package dev.mateustpas.task_manager.infrastructure.security;


import dev.mateustpas.task_manager.business.dto.UsuarioDTO;
import dev.mateustpas.task_manager.infrastructure.client.UsuarioClient;
import dev.mateustpas.task_manager.infrastructure.entity.Usuario;
import dev.mateustpas.task_manager.infrastructure.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class UserDetailsServiceImpl {

    @Autowired
    private final UsuarioClient client;

    // Repositório para acessar dados de usuário no banco de dados
    @Autowired
    private UsuarioRepository usuarioRepository;

    public UserDetails carregaDadosUsuario(String email, String token) {
        UsuarioDTO usuarioDTO = client.buscaUsuarioPorEmail(email, token); //Acha o usuário
        return User   //Transforma o usuário em que achamos num objeto UserDetails
                .withUsername(usuarioDTO.getEmail())
                .password(usuarioDTO.getSenha())
                .build();
    }
}