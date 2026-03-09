package com.danieldev.login.repository;

import com.danieldev.login.database.Conexao;
import com.danieldev.login.model.Usuario;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class UsuarioRepository {

    public Usuario buscarPorEmail(String email) {

        String sql = "SELECT * FROM usuarios WHERE email = ?";

        try(Connection conn = Conexao.conectar()) {
            assert conn != null;
            try(PreparedStatement ps = conn.prepareStatement(sql)) {

                ps.setString(1, email);

                ResultSet rs = ps.executeQuery();

                if(rs.next()) {

                    Usuario usuario = new Usuario();

                    usuario = new Usuario(
                            rs.getString("email"),
                            rs.getString("senha")
                    );

                    return usuario;
                }

            }
        } catch(Exception e) {
            e.printStackTrace();
        }

        return null;
    }

    public void salvar(Usuario usuario) {

        String sql = "INSERT INTO usuarios(email, senha) VALUES (?, ?)";

        try(Connection conn = Conexao.conectar()) {
            assert conn != null;
            try(PreparedStatement ps = conn.prepareStatement(sql)) {

                ps.setString(1, usuario.getEmail());
                ps.setString(2, usuario.getSenha());

                ps.executeUpdate();

            }
        } catch(Exception e) {
            e.printStackTrace();
        }
    }
}