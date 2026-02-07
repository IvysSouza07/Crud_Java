package Tela;

import Modelo.Cliente;
import Modelo.Usuario;
import DAO.ClienteDAO;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class TelaClientes extends JFrame {
    private JTable tabela;
    private DefaultTableModel modeloTabela;
    private ClienteDAO clienteDAO;
    private Usuario usuarioLogado;
    
    private JButton botaoAdicionar, botaoEditar, botaoExcluir, botaoAtualizar;

    public TelaClientes(JFrame parent, Usuario usuarioLogado) {
        this.usuarioLogado = usuarioLogado;
        this.clienteDAO = new ClienteDAO();
        
        setTitle("Gerenciar Clientes");
        setSize(650, 400);
        setLocationRelativeTo(parent);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        
        inicializarComponentes();
        carregarDados();
        
        setVisible(true);
    }

    private void inicializarComponentes() {
        JPanel painelPrincipal = new JPanel(new BorderLayout());

        String[] colunas = {"ID", "Nome", "CPF", "Telefone"};
        modeloTabela = new DefaultTableModel(colunas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        tabela = new JTable(modeloTabela);
        JScrollPane scrollPane = new JScrollPane(tabela);
        painelPrincipal.add(scrollPane, BorderLayout.CENTER);

        JPanel painelBotoes = new JPanel();
        botaoAdicionar = new JButton("Adicionar");
        botaoEditar = new JButton("Editar");
        botaoExcluir = new JButton("Excluir");
        botaoAtualizar = new JButton("Atualizar");
        
        if (!usuarioLogado.isAdmin()) {
            botaoEditar.setEnabled(false);
            botaoExcluir.setEnabled(false);
        }
        
        botaoAdicionar.addActionListener(e -> abrirDialogNovoCliente());
        botaoEditar.addActionListener(e -> editarClienteSelecionado());
        botaoExcluir.addActionListener(e -> excluirClienteSelecionado());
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
        List<Cliente> clientes = clienteDAO.listar();
        
        for (Cliente cliente : clientes) {
            Object[] linha = {
                cliente.getId(),
                cliente.getNome(),
                cliente.getCpf(),
                cliente.getTelefone()
            };
            modeloTabela.addRow(linha);
        }
    }

    private void abrirDialogNovoCliente() {
        new DialogCliente(this, null, e -> {
            Cliente cliente = (Cliente) e.getSource();
            if (cliente != null && clienteDAO.inserir(cliente)) {
                JOptionPane.showMessageDialog(this, "Cliente inserido com sucesso!");
                carregarDados();
            } else {
                JOptionPane.showMessageDialog(this, "Erro ao inserir cliente!", 
                                             "Erro", JOptionPane.ERROR_MESSAGE);
            }
        });
    }

    private void editarClienteSelecionado() {
        int linha = tabela.getSelectedRow();
        if (linha == -1) {
            JOptionPane.showMessageDialog(this, "Selecione um cliente para editar!");
            return;
        }
        
        int id = (int) modeloTabela.getValueAt(linha, 0);
        Cliente cliente = clienteDAO.listar().stream()
                         .filter(c -> c.getId() == id)
                         .findFirst()
                         .orElse(null);
        
        if (cliente != null) {
            new DialogCliente(this, cliente, e -> {
                Cliente clienteAtualizado = (Cliente) e.getSource();
                if (clienteAtualizado != null && clienteDAO.atualizar(clienteAtualizado)) {
                    JOptionPane.showMessageDialog(this, "Cliente atualizado com sucesso!");
                    carregarDados();
                } else {
                    JOptionPane.showMessageDialog(this, "Erro ao atualizar cliente!", 
                                                 "Erro", JOptionPane.ERROR_MESSAGE);
                }
            });
        }
    }

    private void excluirClienteSelecionado() {
        int linha = tabela.getSelectedRow();
        if (linha == -1) {
            JOptionPane.showMessageDialog(this, "Selecione um cliente para excluir!");
            return;
        }
        
        int opcao = JOptionPane.showConfirmDialog(this, "Tem certeza que deseja excluir este cliente?",
                                                  "Confirmação", JOptionPane.YES_NO_OPTION);
        
        if (opcao == JOptionPane.YES_OPTION) {
            int id = (int) modeloTabela.getValueAt(linha, 0);
            if (clienteDAO.excluir(id)) {
                JOptionPane.showMessageDialog(this, "Cliente excluído com sucesso!");
                carregarDados();
            } else {
                JOptionPane.showMessageDialog(this, "Erro ao excluir cliente!", 
                                             "Erro", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}
