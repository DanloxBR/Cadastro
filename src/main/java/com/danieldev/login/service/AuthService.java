package com.danieldev.login.service;

import org.mindrot.jbcrypt.BCrypt;

public class AuthService {

    public String criptografarSenha(String senha) {
        return BCrypt.hashpw(senha, BCrypt.gensalt());
    }

    public boolean verificarSenha(String senha, String hash) {
        return BCrypt.checkpw(senha, hash);
    }
}