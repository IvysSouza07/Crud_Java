package Tela;

import Modelo.Cliente;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class DialogCliente extends JDialog {
    private JTextField campoNome, campoCpf, campoTelefone;
    private JButton botaoSalvar, botaoCancelar;
    private Cliente cliente;

    public DialogCliente(JFrame parent, Cliente cliente, ActionListener onSalvar) {
        super(parent, "Cliente", true);
        this.cliente = cliente;
        
        setSize(350, 200);
        setLocationRelativeTo(parent);
        setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
        setResizable(false);
        
        inicializarComponentes(onSalvar);
        
        if (cliente != null) {
            preencherCampos();
        }
        
        setVisible(true);
    }

    private void inicializarComponentes(ActionListener onSalvar) {
        JPanel painel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.anchor = GridBagConstraints.WEST;

        painel.add(new JLabel("Nome:"), gbc);
        campoNome = new JTextField(20);
        gbc.gridx = 1;
        painel.add(campoNome, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        painel.add(new JLabel("CPF:"), gbc);
        campoCpf = new JTextField(20);
        gbc.gridx = 1;
        painel.add(campoCpf, gbc);

        gbc.gridx = 0;
        gbc.gridy = 2;
        painel.add(new JLabel("Telefone:"), gbc);
        campoTelefone = new JTextField(20);
        gbc.gridx = 1;
        painel.add(campoTelefone, gbc);

        JPanel painelBotoes = new JPanel();
        botaoSalvar = new JButton("Salvar");
        botaoCancelar = new JButton("Cancelar");
        
        botaoSalvar.addActionListener(e -> salvarCliente(onSalvar));
        botaoCancelar.addActionListener(e -> dispose());
        
        painelBotoes.add(botaoSalvar);
        painelBotoes.add(botaoCancelar);
        
        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridwidth = 2;
        painel.add(painelBotoes, gbc);
        
        add(painel);
    }

    private void preencherCampos() {
        campoNome.setText(cliente.getNome());
        campoCpf.setText(cliente.getCpf());
        campoTelefone.setText(cliente.getTelefone());
    }

    private void salvarCliente(ActionListener onSalvar) {
        if (campoNome.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Preencha o nome!", 
                                         "Erro", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        Cliente clienteAtualizado;
        if (cliente == null) {
            clienteAtualizado = new Cliente(
                0,
                campoNome.getText().trim(),
                campoCpf.getText().trim(),
                campoTelefone.getText().trim()
            );
        } else {
            clienteAtualizado = new Cliente(
                cliente.getId(),
                campoNome.getText().trim(),
                campoCpf.getText().trim(),
                campoTelefone.getText().trim()
            );
        }
        
        ActionEvent event = new ActionEvent(clienteAtualizado, ActionEvent.ACTION_PERFORMED, "salvar");
        onSalvar.actionPerformed(event);
        dispose();
    }
}
