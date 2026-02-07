package DAO;

import Modelo.Usuario;
import Conexao.Conexao;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class UsuarioDAO {

    public Usuario autenticar(String login, String senha) {
        Usuario usuario = null;
        String sql = "SELECT * FROM usuarios WHERE login = ? AND senha = ?";
        
        try (PreparedStatement pst = Conexao.getConexao().prepareStatement(sql)) {
            pst.setString(1, login);
            pst.setString(2, senha);
            
            ResultSet rs = pst.executeQuery();
            if (rs.next()) {
                usuario = new Usuario(
                    rs.getInt("id"),
                    rs.getString("nome"),
                    rs.getString("login"),
                    rs.getString("senha"),
                    rs.getInt("nivel_acesso")
                );
            }
        } catch (SQLException e) {
            System.err.println("Erro ao autenticar usuário: " + e.getMessage());
            e.printStackTrace();
        }
        return usuario;
    }

    public List<Usuario> listar() {
        List<Usuario> usuarios = new ArrayList<>();
        String sql = "SELECT * FROM usuarios";
        
        try (PreparedStatement pst = Conexao.getConexao().prepareStatement(sql);
             ResultSet rs = pst.executeQuery()) {
            
            while (rs.next()) {
                usuarios.add(new Usuario(
                    rs.getInt("id"),
                    rs.getString("nome"),
                    rs.getString("login"),
                    rs.getString("senha"),
                    rs.getInt("nivel_acesso")
                ));
            }
        } catch (SQLException e) {
            System.err.println("Erro ao listar usuários: " + e.getMessage());
            e.printStackTrace();
        }
        return usuarios;
    }

    public boolean inserir(Usuario usuario) {
        String sql = "INSERT INTO usuarios (nome, login, senha, nivel_acesso) VALUES (?, ?, ?, ?)";
        
        try (PreparedStatement pst = Conexao.getConexao().prepareStatement(sql)) {
            pst.setString(1, usuario.getNome());
            pst.setString(2, usuario.getLogin());
            pst.setString(3, usuario.getSenha());
            pst.setInt(4, usuario.getNivelAcesso());
            
            return pst.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Erro ao inserir usuário: " + e.getMessage());
            e.printStackTrace();
        }
        return false;
    }

    public boolean atualizar(Usuario usuario) {
        String sql = "UPDATE usuarios SET nome = ?, login = ?, senha = ?, nivel_acesso = ? WHERE id = ?";
        
        try (PreparedStatement pst = Conexao.getConexao().prepareStatement(sql)) {
            pst.setString(1, usuario.getNome());
            pst.setString(2, usuario.getLogin());
            pst.setString(3, usuario.getSenha());
            pst.setInt(4, usuario.getNivelAcesso());
            pst.setInt(5, usuario.getId());
            
            return pst.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Erro ao atualizar usuário: " + e.getMessage());
            e.printStackTrace();
        }
        return false;
    }

    public boolean excluir(int id) {
        String sql = "DELETE FROM usuarios WHERE id = ?";
        
        try (PreparedStatement pst = Conexao.getConexao().prepareStatement(sql)) {
            pst.setInt(1, id);
            return pst.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Erro ao excluir usuário: " + e.getMessage());
            e.printStackTrace();
        }
        return false;
    }
}
