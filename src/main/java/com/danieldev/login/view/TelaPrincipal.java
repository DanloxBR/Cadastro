package com.danieldev.login.view;

import javax.swing.*;

public class TelaPrincipal extends JFrame {

    public TelaPrincipal() {

        setTitle("Sistema");
        setSize(400,300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JLabel mensagem = new JLabel("Bem-vindo ao sistema!");
        mensagem.setBounds(120,120,200,30);

        setLayout(null);
        add(mensagem);

        setLocationRelativeTo(null);
        setVisible(true);
    }
}