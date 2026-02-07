package DAO;

import Modelo.Pedido;
import Conexao.Conexao;
import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class PedidoDAO {

    public List<Pedido> listar() {
        List<Pedido> pedidos = new ArrayList<>();
        String sql = "SELECT p.*, c.nome AS nome_cliente FROM pedidos p " +
                     "INNER JOIN clientes c ON p.cliente_id = c.id";
        
        try (PreparedStatement pst = Conexao.getConexao().prepareStatement(sql);
             ResultSet rs = pst.executeQuery()) {
            
            while (rs.next()) {
                Timestamp ts = rs.getTimestamp("data_pedido");
                LocalDateTime dataPedido = ts.toLocalDateTime();
                
                pedidos.add(new Pedido(
                    rs.getInt("id"),
                    dataPedido,
                    rs.getDouble("valor"),
                    rs.getInt("cliente_id"),
                    rs.getString("nome_cliente")
                ));
            }
        } catch (SQLException e) {
            System.err.println("Erro ao listar pedidos: " + e.getMessage());
            e.printStackTrace();
        }
        return pedidos;
    }

    public boolean inserir(Pedido pedido) {
        String sql = "INSERT INTO pedidos (data_pedido, valor, cliente_id) VALUES (NOW(), ?, ?)";
        
        try (PreparedStatement pst = Conexao.getConexao().prepareStatement(sql)) {
            pst.setDouble(1, pedido.getValor());
            pst.setInt(2, pedido.getClienteId());
            
            return pst.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Erro ao inserir pedido: " + e.getMessage());
            e.printStackTrace();
        }
        return false;
    }

    public boolean atualizar(Pedido pedido) {
        String sql = "UPDATE pedidos SET valor = ?, cliente_id = ? WHERE id = ?";
        
        try (PreparedStatement pst = Conexao.getConexao().prepareStatement(sql)) {
            pst.setDouble(1, pedido.getValor());
            pst.setInt(2, pedido.getClienteId());
            pst.setInt(3, pedido.getId());
            
            return pst.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Erro ao atualizar pedido: " + e.getMessage());
            e.printStackTrace();
        }
        return false;
    }

    public boolean excluir(int id) {
        String sql = "DELETE FROM pedidos WHERE id = ?";
        
        try (PreparedStatement pst = Conexao.getConexao().prepareStatement(sql)) {
            pst.setInt(1, id);
            return pst.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Erro ao excluir pedido: " + e.getMessage());
            e.printStackTrace();
        }
        return false;
    }
}
