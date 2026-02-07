package Tela;

import Modelo.Usuario;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class DialogUsuario extends JDialog {
    private JTextField campoNome, campoLogin;
    private JPasswordField campoSenha;
    private JComboBox<String> comboNivel;
    private JButton botaoSalvar, botaoCancelar;
    private Usuario usuario;

    public DialogUsuario(JFrame parent, Usuario usuario, ActionListener onSalvar) {
        super(parent, "Usuário", true);
        this.usuario = usuario;
        
        setSize(350, 250);
        setLocationRelativeTo(parent);
        setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
        setResizable(false);
        
        inicializarComponentes(onSalvar);
        
        if (usuario != null) {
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
        painel.add(new JLabel("Login:"), gbc);
        campoLogin = new JTextField(20);
        gbc.gridx = 1;
        painel.add(campoLogin, gbc);

        gbc.gridx = 0;
        gbc.gridy = 2;
        painel.add(new JLabel("Senha:"), gbc);
        campoSenha = new JPasswordField(20);
        gbc.gridx = 1;
        painel.add(campoSenha, gbc);

        gbc.gridx = 0;
        gbc.gridy = 3;
        painel.add(new JLabel("Nível:"), gbc);
        comboNivel = new JComboBox<>(new String[]{"Comum", "Admin"});
        gbc.gridx = 1;
        painel.add(comboNivel, gbc);

        JPanel painelBotoes = new JPanel();
        botaoSalvar = new JButton("Salvar");
        botaoCancelar = new JButton("Cancelar");
        
        botaoSalvar.addActionListener(e -> salvarUsuario(onSalvar));
        botaoCancelar.addActionListener(e -> dispose());
        
        painelBotoes.add(botaoSalvar);
        painelBotoes.add(botaoCancelar);
        
        gbc.gridx = 0;
        gbc.gridy = 4;
        gbc.gridwidth = 2;
        painel.add(painelBotoes, gbc);
        
        add(painel);
    }

    private void preencherCampos() {
        campoNome.setText(usuario.getNome());
        campoLogin.setText(usuario.getLogin());
        campoSenha.setText(usuario.getSenha());
        comboNivel.setSelectedIndex(usuario.getNivelAcesso() - 1);
    }

    private void salvarUsuario(ActionListener onSalvar) {
        if (campoNome.getText().trim().isEmpty() || 
            campoLogin.getText().trim().isEmpty() ||
            campoSenha.getPassword().length == 0) {
            JOptionPane.showMessageDialog(this, "Preencha todos os campos!", 
                                         "Erro", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        Usuario usuarioAtualizado;
        if (usuario == null) {
            usuarioAtualizado = new Usuario(
                0,
                campoNome.getText().trim(),
                campoLogin.getText().trim(),
                new String(campoSenha.getPassword()),
                comboNivel.getSelectedIndex() + 1
            );
        } else {
            usuarioAtualizado = new Usuario(
                usuario.getId(),
                campoNome.getText().trim(),
                campoLogin.getText().trim(),
                new String(campoSenha.getPassword()),
                comboNivel.getSelectedIndex() + 1
            );
        }
        
        ActionEvent event = new ActionEvent(usuarioAtualizado, ActionEvent.ACTION_PERFORMED, "salvar");
        onSalvar.actionPerformed(event);
        dispose();
    }
}
