package com.danieldev.login.view;

import com.danieldev.login.controller.AuthController;

import javax.swing.*;

public class TelaLogin extends JFrame {

    private final JTextField campoEmail;
    private final JPasswordField campoSenha;

    public TelaLogin() {

        setTitle("Sistema de Login");
        setSize(350,250);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JLabel labelEmail = new JLabel("Email:");
        labelEmail.setBounds(30,30,80,25);
        add(labelEmail);

        campoEmail = new JTextField();
        campoEmail.setBounds(120,30,180,25);
        add(campoEmail);

        JLabel labelSenha = new JLabel("Senha:");
        labelSenha.setBounds(30,70,80,25);
        add(labelSenha);

        campoSenha = new JPasswordField();
        campoSenha.setBounds(120,70,180,25);
        add(campoSenha);

        JButton botaoLogin = new JButton("Login");
        botaoLogin.setBounds(50,130,110,30);
        add(botaoLogin);

        JButton botaoCadastro = new JButton("Cadastrar");
        botaoCadastro.setBounds(180,130,110,30);
        add(botaoCadastro);

        botaoLogin.addActionListener(e -> realizarLogin());

        botaoCadastro.addActionListener(e -> {

            new TelaCadastro();
            dispose();

        });

        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void realizarLogin() {

        String email = campoEmail.getText();
        String senha = new String(campoSenha.getPassword());

        AuthController controller = new AuthController();

        boolean loginValido = controller.login(email, senha);

        if(loginValido) {

            JOptionPane.showMessageDialog(this,"Login realizado com sucesso!");

            new TelaPrincipal();
            dispose();

        } else {

            JOptionPane.showMessageDialog(this,"Email ou senha inválidos");

        }
    }
}