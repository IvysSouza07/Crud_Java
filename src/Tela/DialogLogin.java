package Tela;

import Modelo.Usuario;
import DAO.UsuarioDAO;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class DialogLogin extends JDialog {
    private JTextField campoLogin;
    private JPasswordField campoSenha;
    private JButton botaoEntrar, botaoCancelar;
    private UsuarioDAO usuarioDAO;

    public DialogLogin(JFrame parent, ActionListener onLoginSuccess) {
        super(parent, "Login", true);
        setSize(300, 150);
        setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(parent);
        setResizable(false);
        
        usuarioDAO = new UsuarioDAO();
        
        inicializarComponentes(onLoginSuccess);
        setVisible(true);
    }

    private void inicializarComponentes(ActionListener onLoginSuccess) {
        JPanel painel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);

        JLabel labelLogin = new JLabel("Login:");
        campoLogin = new JTextField(15);
        gbc.gridx = 0;
        gbc.gridy = 0;
        painel.add(labelLogin, gbc);
        gbc.gridx = 1;
        painel.add(campoLogin, gbc);

        JLabel labelSenha = new JLabel("Senha:");
        campoSenha = new JPasswordField(15);
        gbc.gridx = 0;
        gbc.gridy = 1;
        painel.add(labelSenha, gbc);
        gbc.gridx = 1;
        painel.add(campoSenha, gbc);

        JPanel painelBotoes = new JPanel();
        botaoEntrar = new JButton("Entrar");
        botaoCancelar = new JButton("Cancelar");
        
        botaoEntrar.addActionListener(e -> autenticar(onLoginSuccess));
        botaoCancelar.addActionListener(e -> dispose());
        
        painelBotoes.add(botaoEntrar);
        painelBotoes.add(botaoCancelar);
        
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridwidth = 2;
        painel.add(painelBotoes, gbc);
        
        add(painel);
    }

    private void autenticar(ActionListener onLoginSuccess) {
        String login = campoLogin.getText().trim();
        String senha = new String(campoSenha.getPassword());
        
        if (login.isEmpty() || senha.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Preencha todos os campos!", 
                                         "Erro", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        Usuario usuario = usuarioDAO.autenticar(login, senha);
        
        if (usuario != null) {
            ActionEvent event = new ActionEvent(usuario, ActionEvent.ACTION_PERFORMED, "login");
            onLoginSuccess.actionPerformed(event);
            dispose();
        } else {
            JOptionPane.showMessageDialog(this, "Login ou senha incorretos!", 
                                         "Erro de Autenticação", JOptionPane.ERROR_MESSAGE);
            campoSenha.setText("");
        }
    }
}
