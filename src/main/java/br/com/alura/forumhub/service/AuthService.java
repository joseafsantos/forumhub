package br.com.alura.forumhub.service;

import br.com.alura.forumhub.dto.AuthLoginRequest;
import br.com.alura.forumhub.dto.AuthRegisterRequest;
import br.com.alura.forumhub.model.Usuario;
import br.com.alura.forumhub.repository.UsuarioRepository;
import br.com.alura.forumhub.security.JwtTokenService;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AuthService {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtTokenService tokenService;

    public AuthService(UsuarioRepository usuarioRepository,
                       PasswordEncoder passwordEncoder,
                       AuthenticationManager authenticationManager,
                       JwtTokenService tokenService) {
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
        this.authenticationManager = authenticationManager;
        this.tokenService = tokenService;
    }

    @Transactional
    public void register(AuthRegisterRequest req) {
        if (usuarioRepository.existsByEmail(req.getEmail())) {
            throw new IllegalArgumentException("E-mail já cadastrado");
        }
        String hash = passwordEncoder.encode(req.getSenha());
        Usuario novo = new Usuario(req.getNome(), req.getEmail(), hash);
        usuarioRepository.save(novo);
    }

    public String login(AuthLoginRequest req) {
        var authToken = new UsernamePasswordAuthenticationToken(req.getEmail(), req.getSenha());
        authenticationManager.authenticate(authToken);
        return tokenService.generateToken(req.getEmail());
    }
}
