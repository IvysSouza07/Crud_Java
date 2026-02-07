import Tela.TelaPrincipal;
import javax.swing.SwingUtilities;
import Conexao.Conexao;

public class App {
    
    public static void main(String[] args) {
        validarConexao();

        SwingUtilities.invokeLater(() -> {
            TelaPrincipal telaPrincipal = new TelaPrincipal();
            telaPrincipal.setVisible(true);
        });
    }
    
    private static void validarConexao() {
        try {
            Conexao conexao = new Conexao();
            if (conexao.getConexao() != null) {
                System.out.println("[APP] Conexão com banco de dados estabelecida com sucesso!");
            }
        } catch (Exception e) {
            System.err.println("[ERRO] Falha ao conectar ao banco de dados: " + e.getMessage());
            System.err.println("Verifique se:");
            System.err.println("  1. O MySQL está rodando");
            System.err.println("  2. O banco 'loja_db' foi criado");
            System.err.println("  3. As credenciais em Conexao.java estão corretas");
            System.exit(1);
        }
    }
}
