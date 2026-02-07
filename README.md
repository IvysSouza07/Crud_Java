# Sistema de Loja - Desktop Java com Swing e MySQL

## Descrição

Sistema Desktop completo desenvolvido em Java utilizando **Swing**, **AWT** e **MySQL**, seguindo a arquitetura **DAO (Data Access Object)** e boas práticas acadêmicas. A aplicação implementa um controle de acesso baseado em níveis de usuário com uma interface de tela única que muda de estado conforme o usuário efetua login ou logout.

## Tecnologias Utilizadas

- **Java 8+** - Linguagem de programação
- **Swing** - Interface gráfica (JFrame, JDialog, JMenu, JTable)
- **AWT** - Componentes gráficos auxiliares (GridBagLayout)
- **MySQL** - Banco de dados relacional
- **JDBC** - Conexão com banco de dados
- **PreparedStatement** - Proteção contra SQL Injection

## Estrutura do Projeto

\`\`\`
sistema_loja/
├── src/
│   ├── App.java                 # Ponto de entrada principal da aplicação
│   ├── conexao/
│   │   └── Conexao.java          # Singleton para gerenciar conexão MySQL
│   ├── modelo/
│   │   ├── Usuario.java          # Classe modelo de Usuário
│   │   ├── Cliente.java          # Classe modelo de Cliente
│   │   └── Pedido.java           # Classe modelo de Pedido
│   ├── dao/
│   │   ├── UsuarioDAO.java       # CRUD de Usuários
│   │   ├── ClienteDAO.java       # CRUD de Clientes
│   │   └── PedidoDAO.java        # CRUD de Pedidos
│   └── tela/
│       ├── TelaPrincipal.java    # Janela principal com controle de visibilidade
│       ├── DialogLogin.java      # Dialog modal de login
│       ├── DialogUsuario.java    # Dialog para cadastro de usuários
│       ├── DialogCliente.java    # Dialog para cadastro de clientes
│       └── DialogPedido.java     # Dialog para cadastro de pedidos
├── scripts/
│   └── 01_criar_banco_dados.sql  # Script SQL para criar banco e tabelas
├── bin/                           # Arquivos compilados (.class)
└── README.md                      # Este arquivo
\`\`\`

## GUIA DE INICIALIZAÇÃO - PASSO A PASSO

### PRÉ-REQUISITOS

1. **Java JDK 8+** instalado
   - Verificar: `java -version`
   - Download: https://www.oracle.com/java/technologies/downloads/

2. **MySQL Server 5.7+** em execução
   - Verificar: `mysql -u root -p` (digitando a senha se houver)
   - Download: https://www.mysql.com/downloads/mysql/

3. **MySQL JDBC Driver**
   - Arquivo: `mysql-connector-java-8.0.33.jar` (ou versão similar)
   - Download: https://dev.mysql.com/downloads/connector/j/
   - **Guardar em local acessível (ex: pasta do projeto)**

---

### PASSO 1: CRIAR O BANCO DE DADOS

#### Opção A: Via linha de comando
\`\`\`bash
mysql -u root -p < scripts/01_criar_banco_dados.sql
\`\`\`
Quando pedir senha, digite a senha do MySQL (deixar em branco se não houver)

#### Opção B: Via MySQL Workbench
1. Abrir MySQL Workbench
2. Conectar ao servidor MySQL
3. Abrir `File > Open SQL Script`
4. Selecionar `scripts/01_criar_banco_dados.sql`
5. Clicar em "Execute" (ou Ctrl+Shift+Enter)

#### Opção C: Copiar e colar manualmente
1. Abrir o arquivo `scripts/01_criar_banco_dados.sql`
2. Copiar todo o conteúdo
3. Abrir MySQL Workbench ou terminal MySQL
4. Colar o conteúdo e executar

---

### PASSO 2: CONFIGURAR A CONEXÃO (SE NECESSÁRIO)

Se suas credenciais MySQL forem diferentes, editar `src/conexao/Conexao.java`:

\`\`\`java
private static final String URL = "jdbc:mysql://localhost:3306/sistema_loja";
private static final String USUARIO = "root";          // Seu usuário MySQL
private static final String SENHA = "";                // Sua senha MySQL
\`\`\`

Exemplo com senha:
\`\`\`java
private static final String SENHA = "minha_senha_123";
\`\`\`

---

### PASSO 3: ADICIONAR O DRIVER JDBC

**Option A: Usar classpath durante compilação e execução**
- Baixar `mysql-connector-java-8.0.33.jar`
- Guardar em um local conhecido (ex: `/libs` ou raiz do projeto)

**Option B: Adicionar ao classpath do sistema (Opcional, mais fácil)**

---

### PASSO 4: COMPILAR O PROJETO

Abra o terminal/prompt na pasta raiz do projeto:

\`\`\`bash
# Criar pasta bin se não existir
mkdir bin

# Compilar todos os arquivos Java
# Para Windows:
javac -d bin -cp bin src\conexao\*.java src\modelo\*.java src\dao\*.java src\tela\*.java src\App.java

# Para Linux/Mac:
javac -d bin -cp bin src/conexao/*.java src/modelo/*.java src/dao/*.java src/tela/*.java src/App.java
\`\`\`

Se não tiver erros, os arquivos `.class` serão criados em `bin/`

---

### PASSO 5: EXECUTAR A APLICAÇÃO

A forma recomendada é usar a classe `App.java` como ponto de entrada:

\`\`\`bash
# Para Windows (substitua o caminho do JAR se necessário):
java -cp bin;mysql-connector-java-8.0.33.jar App

# Para Linux/Mac (substitua o caminho do JAR se necessário):
java -cp bin:mysql-connector-java-8.0.33.jar App
\`\`\`

**O que App.java faz:**
1. Valida a conexão com o banco de dados antes de iniciar
2. Exibe mensagens claras se houver problemas
3. Inicia a interface gráfica de forma segura

Se tudo estiver correto, a janela principal abrirá com o menu "Arquivo" > "Login" disponível.

---

## DADOS DE TESTE

O banco vem pré-carregado com dados. Use para testar:

**Usuários (Nível Admin - Acesso Total):**
- Login: `admin`
- Senha: `123456`

**Usuários (Nível Comum - Acesso Limitado):**
- Login: `usuario`
- Senha: `123456`

**Clientes pré-cadastrados:**
- João Silva
- Maria Santos
- Pedro Oliveira

---

## FLUXO DE UTILIZAÇÃO

### 1. Primeira Execução
- Janela abre com apenas "Arquivo > Login" visível
- Clique em "Login"

### 2. Dialog de Login
- Digite usuário e senha
- Clique em "OK"

### 3. Após Logar
- Se **Admin**: Vê menus "Usuários", "Clientes", "Pedidos"
- Se **Comum**: Vê menus "Clientes", "Pedidos" (sem editar/excluir)

### 4. Gerenciar Dados
- Clique em qualquer menu
- JTable mostra registros existentes
- Botões: "Novo", "Editar", "Excluir"

### 5. Logout
- Menu "Arquivo > Logout"
- Volta ao estado inicial

---

## BANCO DE DADOS

### Tabelas Criadas

#### usuarios
\`\`\`
id (PK, Auto-increment)
nome VARCHAR(100)
login VARCHAR(50) UNIQUE
senha VARCHAR(100)
nivel_acesso INT (1=Comum, 2=Admin)
data_criacao TIMESTAMP
\`\`\`

#### clientes
\`\`\`
id (PK, Auto-increment)
nome VARCHAR(100)
cpf VARCHAR(14) UNIQUE
telefone VARCHAR(15)
data_cadastro TIMESTAMP
\`\`\`

#### pedidos
\`\`\`
id (PK, Auto-increment)
data_pedido TIMESTAMP
valor DECIMAL(10,2)
cliente_id INT (FK -> clientes)
\`\`\`

---

## ARQUITETURA

### Padrões Utilizados

1. **DAO (Data Access Object)**
   - Separação entre lógica de negócio e acesso a dados
   - Arquivos: `UsuarioDAO.java`, `ClienteDAO.java`, `PedidoDAO.java`

2. **Singleton**
   - Conexao.java garante única instância de conexão
   - Previne vazamento de recursos

3. **MVC (Model-View-Controller)**
   - **Model**: Classes em `modelo/`
   - **View**: Classes em `tela/` (Swing)
   - **Controller**: Lógica em DAO e TelaPrincipal

---

## MÉTODO CHAVE: `configurarVisibilidade()`

Localizado em `TelaPrincipal.java`, este método é fundamental:

\`\`\`java
private void configurarVisibilidade(Usuario usuario)
\`\`\`

**O que faz:**
- Recebe objeto Usuario (null se deslogado)
- Se null: Oculta todos os menus exceto Login
- Se nível 1 (Comum): Mostra Clientes e Pedidos (editar/excluir desabilitados)
- Se nível 2 (Admin): Mostra tudo com permissão total

**Importância Acadêmica:** Demonstra controle de estado e lógica condicional de interface.

---

## TRATAMENTO DE ERROS COMUNS

| Erro | Causa | Solução |
|------|-------|--------|
| `ClassNotFoundException: Driver MySQL` | JDBC Driver não no classpath | Adicionar JAR ao comando `java -cp` |
| `Connection refused` | MySQL não está rodando | Verificar: `mysql -u root -p` |
| `Access denied for user 'root'@'localhost'` | Credenciais incorretas | Editar `Conexao.java` com senha correta |
| `Database 'sistema_loja' doesn't exist` | Script SQL não foi executado | Rodar: `mysql -u root -p < scripts/01_criar_banco_dados.sql` |

---

## SEGURANÇA IMPLEMENTADA

- **PreparedStatement**: Proteção contra SQL Injection
- **Validação de Login**: Credenciais verificadas no banco
- **Controle de Acesso**: Lógica de permissões por nível

---

## FUNCIONALIDADES IMPLEMENTADAS

✅ Autenticação com validação em banco de dados
✅ Controle de permissões baseado em nível (Admin/Comum)
✅ Tela única com múltiplos estados
✅ CRUD completo (Create, Read, Update, Delete)
✅ JTable para exibição dinâmica de dados
✅ JDialog modal para formulários
✅ Validação de campos obrigatórios
✅ Mensagens de erro/sucesso ao usuário
✅ Logout com limpeza segura de dados
✅ Singleton Pattern para conexão

---

## EXTENSÕES POSSÍVEIS

- Adicionar hash de senha (BCrypt)
- Validação de CPF/Email
- Relatórios em PDF
- Temas L&F (LookAndFeel) customizados
- Testes Unitários (JUnit)
- Internacionalização (i18n)

---

## AUTOR

Desenvolvido para fins acadêmicos

## LICENÇA

Uso livre para fins educacionais
