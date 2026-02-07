package Tela;

import Modelo.Pedido;
import Modelo.Cliente;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.List;

public class DialogPedido extends JDialog {
    private JComboBox<Cliente> comboCliente;
    private JTextField campoValor;
    private JButton botaoSalvar, botaoCancelar;
    private Pedido pedido;

    public DialogPedido(JFrame parent, Pedido pedido, List<Cliente> clientes, ActionListener onSalvar) {
        super(parent, "Pedido", true);
        this.pedido = pedido;
        
        setSize(300, 150);
        setLocationRelativeTo(parent);
        setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
        setResizable(false);
        
        inicializarComponentes(clientes, onSalvar);
        
        if (pedido != null) {
            preencherCampos(clientes);
        }
        
        setVisible(true);
    }

    private void inicializarComponentes(List<Cliente> clientes, ActionListener onSalvar) {
        JPanel painel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.anchor = GridBagConstraints.WEST;

        painel.add(new JLabel("Cliente:"), gbc);
        comboCliente = new JComboBox<>();
        for (Cliente cliente : clientes) {
            comboCliente.addItem(cliente);
        }
        gbc.gridx = 1;
        painel.add(comboCliente, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        painel.add(new JLabel("Valor:"), gbc);
        campoValor = new JTextField(5);
        gbc.gridx = 1;
        painel.add(campoValor, gbc);

        JPanel painelBotoes = new JPanel();
        botaoSalvar = new JButton("Salvar");
        botaoCancelar = new JButton("Cancelar");
        
        botaoSalvar.addActionListener(e -> salvarPedido(onSalvar));
        botaoCancelar.addActionListener(e -> dispose());
        
        painelBotoes.add(botaoSalvar);
        painelBotoes.add(botaoCancelar);
        
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridwidth = 2;
        painel.add(painelBotoes, gbc);
        
        add(painel);
    }

    private void preencherCampos(List<Cliente> clientes) {
        for (Cliente cliente : clientes) {
            if (cliente.getId() == pedido.getClienteId()) {
                comboCliente.setSelectedItem(cliente);
                break;
            }
        }
        campoValor.setText(String.valueOf(pedido.getValor()));
    }

    private void salvarPedido(ActionListener onSalvar) {
        if (comboCliente.getSelectedItem() == null || campoValor.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Preencha todos os campos!", 
                                         "Erro", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        try {
            double valor = Double.parseDouble(campoValor.getText().trim());
            Cliente clienteSelecionado = (Cliente) comboCliente.getSelectedItem();
            
            Pedido pedidoAtualizado;
            if (pedido == null) {
                pedidoAtualizado = new Pedido(
                    0,
                    null,
                    valor,
                    clienteSelecionado.getId(),
                    clienteSelecionado.getNome()
                );
            } else {
                pedidoAtualizado = new Pedido(
                    pedido.getId(),
                    pedido.getDataPedido(),
                    valor,
                    clienteSelecionado.getId(),
                    clienteSelecionado.getNome()
                );
            }
            
            ActionEvent event = new ActionEvent(pedidoAtualizado, ActionEvent.ACTION_PERFORMED, "salvar");
            onSalvar.actionPerformed(event);
            dispose();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Valor inválido!", 
                                         "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }
}
