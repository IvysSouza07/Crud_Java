package Tela;

import Modelo.Usuario;
import DAO.UsuarioDAO;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class TelaUsuarios extends JFrame {
    private JTable tabela;
    private DefaultTableModel modeloTabela;
    private UsuarioDAO usuarioDAO;
    private Usuario usuarioLogado;
    
    private JButton botaoAdicionar, botaoEditar, botaoExcluir, botaoAtualizar;

    public TelaUsuarios(JFrame parent, Usuario usuarioLogado) {
        this.usuarioLogado = usuarioLogado;
        this.usuarioDAO = new UsuarioDAO();
        
        setTitle("Gerenciar Usuários");
        setSize(600, 400);
        setLocationRelativeTo(parent);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        
        inicializarComponentes();
        carregarDados();
        
        setVisible(true);
    }

    private void inicializarComponentes() {
        JPanel painelPrincipal = new JPanel(new BorderLayout());

        String[] colunas = {"ID", "Nome", "Login", "Nível"};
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
        
        botaoAdicionar.addActionListener(e -> abrirDialogNovoUsuario());
        botaoEditar.addActionListener(e -> editarUsuarioSelecionado());
        botaoExcluir.addActionListener(e -> excluirUsuarioSelecionado());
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
        List<Usuario> usuarios = usuarioDAO.listar();
        
        for (Usuario usuario : usuarios) {
            Object[] linha = {
                usuario.getId(),
                usuario.getNome(),
                usuario.getLogin(),
                usuario.isAdmin() ? "Admin" : "Comum"
            };
            modeloTabela.addRow(linha);
        }
    }

    private void abrirDialogNovoUsuario() {
        new DialogUsuario(this, null, e -> {
            Usuario usuario = (Usuario) e.getSource();
            if (usuario != null && usuarioDAO.inserir(usuario)) {
                JOptionPane.showMessageDialog(this, "Usuário inserido com sucesso!");
                carregarDados();
            } else {
                JOptionPane.showMessageDialog(this, "Erro ao inserir usuário!", 
                                             "Erro", JOptionPane.ERROR_MESSAGE);
            }
        });
    }

    private void editarUsuarioSelecionado() {
        int linha = tabela.getSelectedRow();
        if (linha == -1) {
            JOptionPane.showMessageDialog(this, "Selecione um usuário para editar!");
            return;
        }
        
        int id = (int) modeloTabela.getValueAt(linha, 0);
        Usuario usuario = usuarioDAO.listar().stream()
                          .filter(u -> u.getId() == id)
                          .findFirst()
                          .orElse(null);
        
        if (usuario != null) {
            new DialogUsuario(this, usuario, e -> {
                Usuario usuarioAtualizado = (Usuario) e.getSource();
                if (usuarioAtualizado != null && usuarioDAO.atualizar(usuarioAtualizado)) {
                    JOptionPane.showMessageDialog(this, "Usuário atualizado com sucesso!");
                    carregarDados();
                } else {
                    JOptionPane.showMessageDialog(this, "Erro ao atualizar usuário!", 
                                                 "Erro", JOptionPane.ERROR_MESSAGE);
                }
            });
        }
    }

    private void excluirUsuarioSelecionado() {
        int linha = tabela.getSelectedRow();
        if (linha == -1) {
            JOptionPane.showMessageDialog(this, "Selecione um usuário para excluir!");
            return;
        }
        
        int opcao = JOptionPane.showConfirmDialog(this, "Tem certeza que deseja excluir este usuário?",
                                                  "Confirmação", JOptionPane.YES_NO_OPTION);
        
        if (opcao == JOptionPane.YES_OPTION) {
            int id = (int) modeloTabela.getValueAt(linha, 0);
            if (usuarioDAO.excluir(id)) {
                JOptionPane.showMessageDialog(this, "Usuário excluído com sucesso!");
                carregarDados();
            } else {
                JOptionPane.showMessageDialog(this, "Erro ao excluir usuário!", 
                                             "Erro", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}
