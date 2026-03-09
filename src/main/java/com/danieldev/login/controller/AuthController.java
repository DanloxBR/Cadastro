package com.danieldev.login.controller;

import com.danieldev.login.model.Usuario;
import com.danieldev.login.repository.UsuarioRepository;
import com.danieldev.login.service.AuthService;

public class AuthController {

    private final UsuarioRepository repository = new UsuarioRepository();
    private final AuthService authService = new AuthService();

    public boolean cadastrar(String email, String senha) {

        Usuario usuarioExistente = repository.buscarPorEmail(email);

        if(usuarioExistente != null) {
            return false;
        }

        String senhaHash = authService.criptografarSenha(senha);

        Usuario usuario = new Usuario(email, senhaHash);

        repository.salvar(usuario);

        return false;
    }

    public boolean login(String email, String senha) {

        Usuario usuario = repository.buscarPorEmail(email);

        if(usuario == null) {
            return false;
        }

        return authService.verificarSenha(senha, usuario.getSenha());
    }
}