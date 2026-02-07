package Tela;

import Modelo.Usuario;
import DAO.UsuarioDAO;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class TelaPrincipal extends JFrame {
    private Usuario usuarioLogado;
    
    private JMenuBar barraMenu;
    private JMenu menuArquivo, menuUsuarios, menuClientes, menuPedidos;
    private JMenuItem itemLogin, itemLogout;
    
    private JLabel labelBemVindo;
    private JPanel painelPrincipal;

    public TelaPrincipal() {
        setTitle("Crud Loja");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        
        inicializarComponentes();
        configurarVisibilidade(null); // Inicia deslogado
        
        setVisible(true);
    }

    private void inicializarComponentes() {
        barraMenu = new JMenuBar();

        menuArquivo = new JMenu("Arquivo");
        itemLogin = new JMenuItem("Login");
        itemLogin.addActionListener(e -> abrirDialogLogin());
        menuArquivo.add(itemLogin);
        
        itemLogout = new JMenuItem("Logout");
        itemLogout.addActionListener(e -> fazerLogout());
        menuArquivo.add(itemLogout);

        menuUsuarios = new JMenu("Usuários");
        JMenuItem itemCadastroUsuarios = new JMenuItem("Gerenciar Usuários");
        itemCadastroUsuarios.addActionListener(e -> abrirTelaUsuarios());
        menuUsuarios.add(itemCadastroUsuarios);

        menuClientes = new JMenu("Clientes");
        JMenuItem itemCadastroClientes = new JMenuItem("Gerenciar Clientes");
        itemCadastroClientes.addActionListener(e -> abrirTelaClientes());
        menuClientes.add(itemCadastroClientes);

        menuPedidos = new JMenu("Pedidos");
        JMenuItem itemCadastroPedidos = new JMenuItem("Gerenciar Pedidos");
        itemCadastroPedidos.addActionListener(e -> abrirTelaPedidos());
        menuPedidos.add(itemCadastroPedidos);
        
        barraMenu.add(menuArquivo);
        barraMenu.add(menuUsuarios);
        barraMenu.add(menuClientes);
        barraMenu.add(menuPedidos);
        setJMenuBar(barraMenu);

        painelPrincipal = new JPanel();
        painelPrincipal.setLayout(new BorderLayout());
        
        labelBemVindo = new JLabel("Bem-vindo ao Sistema de Loja");
        labelBemVindo.setFont(new Font("Arial", Font.BOLD, 18));
        labelBemVindo.setHorizontalAlignment(JLabel.CENTER);
        
        painelPrincipal.add(labelBemVindo, BorderLayout.CENTER);
        add(painelPrincipal);
    }

    private void configurarVisibilidade(Usuario usuario) {
        if (usuario == null) {
            itemLogin.setVisible(true);
            itemLogout.setVisible(false);
            menuUsuarios.setVisible(false);
            menuClientes.setVisible(false);
            menuPedidos.setVisible(false);
            labelBemVindo.setText("Bem-vindo ao Sistema de Loja - Faça login para continuar");
            this.usuarioLogado = null;
        } else {
            itemLogin.setVisible(false);
            itemLogout.setVisible(true);
            labelBemVindo.setText("Bem-vindo, " + usuario.getNome());
            this.usuarioLogado = usuario;
            
            if (usuario.isAdmin()) {
                menuUsuarios.setVisible(true);
                menuClientes.setVisible(true);
                menuPedidos.setVisible(true);
            } else {
                menuUsuarios.setVisible(false);
                menuClientes.setVisible(true);
                menuPedidos.setVisible(true);
            }
        }
    }

    private void abrirDialogLogin() {
        new DialogLogin(this, e -> {
            Usuario usuario = (Usuario) e.getSource();
            if (usuario != null) {
                configurarVisibilidade(usuario);
            }
        });
    }

    private void fazerLogout() {
        configurarVisibilidade(null);
        JOptionPane.showMessageDialog(this, "Logout realizado com sucesso!");
    }

    private void abrirTelaUsuarios() {
        new TelaUsuarios(this, usuarioLogado);
    }

    private void abrirTelaClientes() {
        new TelaClientes(this, usuarioLogado);
    }

    private void abrirTelaPedidos() {
        new TelaPedidos(this, usuarioLogado);
    }
}

