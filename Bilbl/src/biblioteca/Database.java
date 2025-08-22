package biblioteca;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Database implements Repositorio{
    private static final String URL = "jdbc:mysql://localhost:3306/biblioteca";
    private static final String USER = "root"; 
    private static final String PASSWORD = "";  

    public static Connection getConnection() throws SQLException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            return DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (ClassNotFoundException e) {
            throw new SQLException("Driver do MySQL não encontrado!", e);
        }
    }

    public static void main(String[] args) {
        try (Connection conn = getConnection()) {
            if (conn != null) {
                System.out.println("Conexão estabelecida com sucesso!");
            } else {
                System.out.println("Falha ao estabelecer conexão.");
            }
        } catch (SQLException e) {
            System.out.println("Erro ao conectar ao banco de dados: " + e.getMessage());
        }
    }
    @Override
    public void addUsuario(Usuario usuario) throws SQLException {
        String sql = "INSERT INTO usuario (nome, telefone, cpf, endereço) VALUES (?, ?, ?, ?)";
        
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
             
            stmt.setString(1, usuario.getNome());
            stmt.setString(2, usuario.getTelefone());
            stmt.setString(3, usuario.getCpf());
            stmt.setString(4, usuario.getEndereco());
            
            stmt.executeUpdate();
        }
    }
    @Override
    // Método para adicionar um empréstimo ao banco de dados
    public void addEmprestimo(Emprestimo emprestimo) throws SQLException {
        String sql = "INSERT INTO empreestimo (nome, data_emprestimo, cpf) VALUES (?, ?, ?)";
        
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS)) {
             
            stmt.setString(1, emprestimo.getLivro().getTitulo());
            stmt.setTimestamp(2, new java.sql.Timestamp(emprestimo.getDataEmprestimo().getTime()));
            stmt.setString(3, emprestimo.getCpf());
            stmt.executeUpdate();
            
            // Recuperar o ID gerado para o empréstimo, se necessário
            try (ResultSet generatedKeys = stmt.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    int idEmprestimo = generatedKeys.getInt(1);
                    // Você pode armazenar ou utilizar o ID conforme necessário
                }
            }
        }
    }
    @Override
    // Método para verificar se um usuário existe pelo CPF
    public boolean usuarioExiste(String cpf) throws SQLException {
        String sql = "SELECT COUNT(*) FROM usuario WHERE cpf = ?";
        
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
             
            stmt.setString(1, cpf);
            
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1) > 0;
                }
            }
        }
        return false;
    }
    
   
    
    public void addLivro(Livro livro) throws Exception {
        String sql = "INSERT INTO livro (nome, ano, preço) VALUES (?, ?, ?)";
        
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
             
            stmt.setString(1, livro.getTitulo());
            stmt.setInt(2, livro.getAno());
            stmt.setFloat(3, (float) livro.getPreco());
            
            stmt.executeUpdate();
        }
    }
    
    @Override
    public List<Livro> listarLivros() throws Exception {
        List<Livro> livros = new ArrayList<>();
        String sql = "SELECT * FROM livro";

        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                String nome = rs.getString("nome");
                int ano = rs.getInt("ano");
                float preco = rs.getFloat("preço");
                livros.add(new Livro(nome, ano, preco));
            }
        }
        return livros;
    }
    @Override
    public void deletarUsuario(Usuario usuario) throws Exception {
        // remover o usuário do banco
        String sql = "DELETE FROM usuario WHERE cpf = ?";

        try (Connection conn = getConnection(); // Usa o método de conexão existente
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            // Seta o valor do CPF no SQL
            stmt.setString(1, usuario.getCpf());

            // Executa o comando de remoção
            int affectedRows = stmt.executeUpdate();
            
            if (affectedRows > 0) {
                System.out.println("Usuário removido do banco de dados.");
            } else {
                System.out.println("Nenhum usuário com esse CPF foi encontrado no banco de dados.");
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
            throw new Exception("Erro ao remover usuário do banco de dados.");
        }
    }
    @Override
    public boolean livroExiste(String titulo) throws Exception {
        String sql = "SELECT COUNT(*) FROM livro WHERE nome = ?";

        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, titulo);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1) > 0;
                }
            }
        }
        return false;
    }

    @Override
    public void adddLivro(Livro livro) throws Exception {
        String sql = "INSERT INTO livro (nome, ano, preço) VALUES (?, ?, ?)";

        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, livro.getTitulo());
            stmt.setInt(2, livro.getAno());
            stmt.setFloat(3, (float) livro.getPreco());

            stmt.executeUpdate();
        }
    }
    
    public void atualizarDataDevolucao(String cpf, Date dataDevolucao) throws SQLException {
        String sql = "UPDATE empreestimo SET data_devolução = ? WHERE cpf = ? AND data_devolução IS NULL"; 
        try (Connection conn = getConnection(); PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setTimestamp(1, new java.sql.Timestamp(dataDevolucao.getTime())); 
            pstmt.setString(2, cpf);
            pstmt.executeUpdate();
        }catch (Exception e) {
			e.printStackTrace();
		}
    }


}
    

    

