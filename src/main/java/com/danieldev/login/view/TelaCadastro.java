package com.danieldev.login.view;

import com.danieldev.login.controller.AuthController;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class TelaCadastro extends JFrame {

    private final JTextField campoEmail;
    private final JPasswordField campoSenha;

    public TelaCadastro() {

        setTitle("Cadastro de Usuário");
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

        JButton botaoCadastrar = new JButton("Cadastrar");
        botaoCadastrar.setBounds(50,130,110,30);
        add(botaoCadastrar);

        JButton botaoVoltar = new JButton("Voltar");
        botaoVoltar.setBounds(180,130,110,30);
        add(botaoVoltar);

        botaoCadastrar.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {

                cadastrarUsuario();

            }
        });

        botaoVoltar.addActionListener(e -> {

            new TelaLogin();
            dispose();

        });

        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void cadastrarUsuario() {

        String email = campoEmail.getText();
        String senha = new String(campoSenha.getPassword());

        AuthController controller = new AuthController();

        boolean sucesso = controller.cadastrar(email, senha);

        if(sucesso) {

            JOptionPane.showMessageDialog(this,"Usuário cadastrado com sucesso!");

            new TelaLogin();
            dispose();

        } else {

            JOptionPane.showMessageDialog(this,"Email já cadastrado!");

        }

    }
}