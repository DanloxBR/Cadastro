package com.danieldev.login.model;

import lombok.Getter;

@Getter
public class Usuario {

    private String email;
    private String senha;

    public Usuario() {}

    public Usuario(String email, String senha) {
        this.email = email;
        this.senha = senha;
    }
}