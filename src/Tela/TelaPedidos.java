package Tela;

import Modelo.Pedido;
import Modelo.Cliente;
import Modelo.Usuario;
import DAO.PedidoDAO;
import DAO.ClienteDAO;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class TelaPedidos extends JFrame {
    private JTable tabela;
    private DefaultTableModel modeloTabela;
    private PedidoDAO pedidoDAO;
    private ClienteDAO clienteDAO;
    private Usuario usuarioLogado;
    
    private JButton botaoAdicionar, botaoEditar, botaoExcluir, botaoAtualizar;

    public TelaPedidos(JFrame parent, Usuario usuarioLogado) {
        this.usuarioLogado = usuarioLogado;
        this.pedidoDAO = new PedidoDAO();
        this.clienteDAO = new ClienteDAO();
        
        setTitle("Gerenciar Pedidos");
        setSize(700, 400);
        setLocationRelativeTo(parent);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        
        inicializarComponentes();
        carregarDados();
        
        setVisible(true);
    }

    private void inicializarComponentes() {
        JPanel painelPrincipal = new JPanel(new BorderLayout());

        String[] colunas = {"ID", "Data", "Valor", "Cliente"};
        modeloTabela = new DefaultTableModel(colunas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        tabela = new JTable(modeloTabela);
        JScrollPane scrollPane = new JScrollPane(tabela);
        painelPrincipal.add(scrollPane, BorderLayout.CENTER);
        
        // Painel de botões
        JPanel painelBotoes = new JPanel();
        botaoAdicionar = new JButton("Adicionar");
        botaoEditar = new JButton("Editar");
        botaoExcluir = new JButton("Excluir");
        botaoAtualizar = new JButton("Atualizar");
        
        if (!usuarioLogado.isAdmin()) {
            botaoEditar.setEnabled(false);
            botaoExcluir.setEnabled(false);
        }
        
        botaoAdicionar.addActionListener(e -> abrirDialogNovoPedido());
        botaoEditar.addActionListener(e -> editarPedidoSelecionado());
        botaoExcluir.addActionListener(e -> excluirPedidoSelecionado());
        botaoAtualizar.addActionListener(e -> carregarDados());
        
        painelBotoes.add(botaoAdicionar);
        painelBotoes.add(botaoEditar);
        painelBotoes.add(botaoExcluir);
        painelBotoes.add(botaoAtualizar);
        
        painelPrincipal.add(painelBotoes, BorderLayout.SOUTH);
        add(painelPrincipal);
    }

    private void carregarDados() {
        modeloTabela.setRowCount(0);
        List<Pedido> pedidos = pedidoDAO.listar();
        
        for (Pedido pedido : pedidos) {
            Object[] linha = {
                pedido.getId(),
                pedido.getDataPedido(),
                String.format("R$ %.2f", pedido.getValor()),
                pedido.getNomeCliente()
            };
            modeloTabela.addRow(linha);
        }
    }

    private void abrirDialogNovoPedido() {
        new DialogPedido(this, null, clienteDAO.listar(), e -> {
            Pedido pedido = (Pedido) e.getSource();
            if (pedido != null && pedidoDAO.inserir(pedido)) {
                JOptionPane.showMessageDialog(this, "Pedido inserido com sucesso!");
                carregarDados();
            } else {
                JOptionPane.showMessageDialog(this, "Erro ao inserir pedido!", 
                                             "Erro", JOptionPane.ERROR_MESSAGE);
            }
        });
    }

    private void editarPedidoSelecionado() {
        int linha = tabela.getSelectedRow();
        if (linha == -1) {
            JOptionPane.showMessageDialog(this, "Selecione um pedido para editar!");
            return;
        }
        
        int id = (int) modeloTabela.getValueAt(linha, 0);
        Pedido pedido = pedidoDAO.listar().stream()
                       .filter(p -> p.getId() == id)
                       .findFirst()
                       .orElse(null);
        
        if (pedido != null) {
            new DialogPedido(this, pedido, clienteDAO.listar(), e -> {
                Pedido pedidoAtualizado = (Pedido) e.getSource();
                if (pedidoAtualizado != null && pedidoDAO.atualizar(pedidoAtualizado)) {
                    JOptionPane.showMessageDialog(this, "Pedido atualizado com sucesso!");
                    carregarDados();
                } else {
                    JOptionPane.showMessageDialog(this, "Erro ao atualizar pedido!", 
                                                 "Erro", JOptionPane.ERROR_MESSAGE);
                }
            });
        }
    }

    private void excluirPedidoSelecionado() {
        int linha = tabela.getSelectedRow();
        if (linha == -1) {
            JOptionPane.showMessageDialog(this, "Selecione um pedido para excluir!");
            return;
        }
        
        int opcao = JOptionPane.showConfirmDialog(this, "Tem certeza que deseja excluir este pedido?",
                                                  "Confirmação", JOptionPane.YES_NO_OPTION);
        
        if (opcao == JOptionPane.YES_OPTION) {
            int id = (int) modeloTabela.getValueAt(linha, 0);
            if (pedidoDAO.excluir(id)) {
                JOptionPane.showMessageDialog(this, "Pedido excluído com sucesso!");
                carregarDados();
            } else {
                JOptionPane.showMessageDialog(this, "Erro ao excluir pedido!", 
                                             "Erro", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}
