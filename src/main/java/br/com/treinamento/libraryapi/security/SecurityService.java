package br.com.treinamento.libraryapi.security;

import br.com.treinamento.libraryapi.model.Usuario;
import br.com.treinamento.libraryapi.service.UsuarioService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class SecurityService {

    private final UsuarioService usuarioService;

    public Usuario obterUsuarioLogado() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        UserDetails userDetais = (UserDetails) authentication.getPrincipal();

        String login = userDetais.getUsername();
        return usuarioService.obterPorLogin(login);

    }
}
