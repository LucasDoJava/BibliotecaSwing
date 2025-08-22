package biblioteca;

import java.awt.EventQueue;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JOptionPane;
import javax.swing.JLabel;
import java.awt.Color;
import java.awt.Font;
import java.awt.HeadlessException;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class BibliotecaSwing extends JFrame {
	private Database database;
    private static final long serialVersionUID = 1L;
    private JPanel contentPane;
    private Biblioteca biblioteca;
    private Usuario usuarioLogado;

    public static void main(String[] args) {
    	
        EventQueue.invokeLater(() -> {
            try {
                BibliotecaSwing frame = new BibliotecaSwing();
                frame.setVisible(true);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }
    
    public BibliotecaSwing() {
        biblioteca = new Biblioteca();
        inicializarLivros();
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 679, 471);
        contentPane = new JPanel();
        contentPane.setBackground(new Color(128, 128, 64));
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        setContentPane(contentPane);
        contentPane.setLayout(null);
        
        JButton btnListarLivros = new JButton("Listar Livros");
        btnListarLivros.setFont(new Font("Tahoma", Font.PLAIN, 15));
        btnListarLivros.setBounds(38, 150, 144, 41);
        btnListarLivros.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
            	try {
					listarLivros();
				} catch (Exception e1) {
					// TODO Auto-generated catch block
					e1.printStackTrace();
				}
            }
        });
        contentPane.add(btnListarLivros);
        
        JButton btnPegarLivros = new JButton("Pegar Livros");
        btnPegarLivros.setFont(new Font("Tahoma", Font.PLAIN, 15));
        btnPegarLivros.setBounds(218, 150, 163, 41);
        btnPegarLivros.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                pegarLivros();
            }
        });
        contentPane.add(btnPegarLivros);
        
        JButton btnDevolverLivros = new JButton("Devolver Livros");
        btnDevolverLivros.setFont(new Font("Tahoma", Font.PLAIN, 15));
        btnDevolverLivros.setBounds(444, 150, 163, 41);
        btnDevolverLivros.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                devolverLivros();
            }
        });
        contentPane.add(btnDevolverLivros);
  
        
        JButton btnSair = new JButton("Sair");
        btnSair.setForeground(new Color(255, 0, 0));
        btnSair.setFont(new Font("Tahoma", Font.PLAIN, 15));
        btnSair.setBounds(318, 313, 129, 41);
        btnSair.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                System.exit(0);
            }
        });
        contentPane.add(btnSair);
        
        JLabel lblNewLabel_2 = new JLabel("Biblioteca Virtual");
        lblNewLabel_2.setForeground(new Color(255, 255, 128));
        lblNewLabel_2.setFont(new Font("Tahoma", Font.BOLD, 24));
        lblNewLabel_2.setBounds(218, 34, 207, 33);
        contentPane.add(lblNewLabel_2);
        
        JButton btnLogin = new JButton("Login");
        btnLogin.setForeground(new Color(0, 128, 192));
        btnLogin.setFont(new Font("Tahoma", Font.PLAIN, 15));
        btnLogin.setBounds(174, 313, 129, 41);
        btnLogin.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                fazerLogin();
            }
        });
        contentPane.add(btnLogin);
        
        JLabel lblNewLabel = new JLabel("");
        lblNewLabel.setIcon(new ImageIcon("C:\\Users\\Lucas\\Downloads\\livraria-1200x675.jpg"));
        lblNewLabel.setBounds(54, 22, 553, 66);
        contentPane.add(lblNewLabel);
        
        JButton btnNewButton = new JButton("Deletar Usuário");
        btnNewButton.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        		deletarUsuario();
        	}
        });
        btnNewButton.setFont(new Font("Tahoma", Font.PLAIN, 15));
        btnNewButton.setBounds(218, 226, 163, 41);
        contentPane.add(btnNewButton);
        
        database = new Database();
    }

    private void inicializarLivros() {
        biblioteca.adicionarLivro(new Livro("O Alquimista", 1988, 25.00));
        biblioteca.adicionarLivro(new Livro("A Divina Comédia", 1843, 30.00));
        biblioteca.adicionarLivro(new Livro("Dom Quixote", 1605, 50.00));
        biblioteca.adicionarLivro(new Livro("Frankenstein", 1818, 25.00));
        biblioteca.adicionarLivro(new Livro("1984", 1949, 20.00));
    }

    private void inicializarLivrosNoBanco() throws Exception {
        List<Livro> livrosPredefinidos = List.of(
            new Livro("O Alquimista", 1988, 25.00),
            new Livro("A Divina Comédia", 1843, 30.00),
            new Livro("Dom Quixote", 1605, 50.00),
            new Livro("Frankenstein", 1818, 25.00),
            new Livro("1984", 1949, 20.00)
        );

        for (Livro livro : livrosPredefinidos) {
            try {
                if (!database.livroExiste(livro.getTitulo())) {
                    database.addLivro(livro);
                }
            } catch (SQLException e) {
                // Logar o erro ou informar ao usuário
                System.err.println("Erro ao adicionar livro '" + livro.getTitulo() + "': " + e.getMessage());
            }
        }
    }

    private void listarLivros() throws Exception {
        try {
            // Listar os livros do banco de dados
            List<Livro> livros = database.listarLivros();
            StringBuilder livrosTexto = new StringBuilder("Livros Disponíveis:\n");
            if (livros.isEmpty()) {
                livrosTexto.append("Nenhum livro disponível.");
            } else {
                for (Livro livro : livros) {
                    livrosTexto.append(livro).append("\n");
                }
            }
            JOptionPane.showMessageDialog(this, livrosTexto.toString());
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Erro ao listar livros: " + e.getMessage());
        }
    }

    private void pegarLivros() {
        if (usuarioLogado == null) {
            JOptionPane.showMessageDialog(this, "Você precisa estar logado para pegar um livro.");
            return;
        }

        // Exibe informações sobre os empréstimos do usuário
        List<Emprestimo> emprestimosUsuario = biblioteca.getEmprestimos()
                .stream()
                .filter(e -> e.getUsuario().getCpf().equals(usuarioLogado.getCpf()) && e.getDataDevolucao() == null)
                .toList();

        if (!emprestimosUsuario.isEmpty()) {
            StringBuilder emprestimosTexto = new StringBuilder("Empréstimos atuais deste usuário:\n");
            for (Emprestimo emprestimo : emprestimosUsuario) {
                emprestimosTexto.append(emprestimo).append("\n");
            }
            JOptionPane.showMessageDialog(this, emprestimosTexto.toString());
        } else {
            JOptionPane.showMessageDialog(this, "Este usuário não tem empréstimos pendentes.");
        }

        // Lista de livros disponíveis para pegar
        List<Livro> livrosDisponiveis = biblioteca.getLivroDisponivel();
        if (livrosDisponiveis.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Nenhum livro disponível para pegar.");
            return;
        }

        StringBuilder livrosTexto = new StringBuilder("Escolha um livro para pegar:\n");
        for (int i = 0; i < livrosDisponiveis.size(); i++) {
            livrosTexto.append(i + 1).append(". ").append(livrosDisponiveis.get(i).getTitulo()).append("\n");
        }

        String input = JOptionPane.showInputDialog(this, livrosTexto.toString());

        if (input != null && !input.isEmpty()) {
            try {
                int indice = Integer.parseInt(input) - 1;
                if (indice >= 0 && indice < livrosDisponiveis.size()) {
                    Livro livroEscolhido = livrosDisponiveis.get(indice);

                    // Cria um novo empréstimo
                    Emprestimo novoEmprestimo = new Emprestimo(livroEscolhido, usuarioLogado, new java.util.Date(), usuarioLogado.getCpf());
                    boolean emprestado = biblioteca.emprestarLivro(livroEscolhido.getTitulo(), usuarioLogado);

                    if (emprestado) {
                        // Adiciona empréstimo no banco de dados usando a classe Database
                        database.addEmprestimo(novoEmprestimo);

                        JOptionPane.showMessageDialog(this, "Você pegou o livro: " + livroEscolhido.getTitulo());
                    } else {
                        JOptionPane.showMessageDialog(this, "O livro não está disponível!");
                    }
                } else {
                    JOptionPane.showMessageDialog(this, "Número inválido. Tente novamente.");
                }
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(this, "Entrada inválida. Por favor, insira um número.");
            } catch (SQLException e) {
                JOptionPane.showMessageDialog(this, "Erro ao registrar empréstimo: " + e.getMessage());
            }
        }
    }

    private void devolverLivros() {
        List<Emprestimo> emprestimos = biblioteca.getEmprestimos();
        if (emprestimos.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Sem livros para devolver!");
            return;
        }

        StringBuilder livrosTexto = new StringBuilder("Livros Emprestados:\n");
        for (int i = 0; i < emprestimos.size(); i++) {
            livrosTexto.append(i + 1).append(". ").append(emprestimos.get(i)).append("\n");
        }

        String input = JOptionPane.showInputDialog(this, livrosTexto.toString() + "\nDigite o número do livro que deseja devolver:");

        if (input != null && !input.isEmpty()) {
   
                int indice = Integer.parseInt(input) - 1;
                if (indice >= 0 && indice < emprestimos.size()) {
                    Emprestimo emprestimo = emprestimos.get(indice);
                    Livro livro = emprestimo.getLivro(); // Obter o livro
                    double precoLivro = livro.getPreco(); // Preço do livro

                    String diasInput = JOptionPane.showInputDialog(this, "Quantos dias você ficou com o livro?");
                    if (diasInput != null && !diasInput.isEmpty()) {
                        int dias = Integer.parseInt(diasInput);

                        // Calcular o total a pagar
                        double total = precoLivro; // Preço do livro
                        if (dias > 28) {
                            total += (dias - 28) * Biblioteca.Juros; // Adicionar juros
                        }

                        // Registrar a data atual
                        Date dataDevolucao = new Date();

                        // Realizar a devolução do livro
                        if (biblioteca.devolucaoLivro(livro.getTitulo(), dias)) {
                            // Set the return date in the Emprestimo object
                            emprestimo.setDataDevolucao(dataDevolucao);

                            try {                          
									emprestimo.atualizarDataDevolucaoNoBanco();
								
	                                // Display a success message
	                                JOptionPane.showMessageDialog(this, "Livro devolvido com sucesso!");
	                            } catch (Exception e) {
	                                JOptionPane.showMessageDialog(this, "Erro ao atualizar data de devolução: " + e.getMessage());
	                            }
                        } else {
                            JOptionPane.showMessageDialog(this, "Erro ao devolver o livro.");
                        }
                    }
        }
    }
        
  }
        




    private void fazerLogin() throws HeadlessException {
        String nome = JOptionPane.showInputDialog(this, "Digite seu nome:");
        String telefone = JOptionPane.showInputDialog(this, "Digite seu telefone:");
        String cpf = JOptionPane.showInputDialog(this, "Digite seu CPF:");
        String endereco = JOptionPane.showInputDialog(this, "Digite seu endereço:");

        if (nome != null && telefone != null && cpf != null && endereco != null) {
            usuarioLogado = new Usuario(nome, telefone, cpf, endereco);
            biblioteca.adicionarUsuario(usuarioLogado);

            // Inserir os dados no banco de dados usando a classe Database
            try {
                // Verificar se o usuário já existe
                if (!database.usuarioExiste(cpf)) {
                    database.addUsuario(usuarioLogado);
                    JOptionPane.showMessageDialog(this, "Usuário cadastrado com sucesso no banco de dados e logado!");
                } else {
                    JOptionPane.showMessageDialog(this, "Usuário já existe. Logado com sucesso!");
                }
            } catch (SQLException e) {
                JOptionPane.showMessageDialog(this, "Erro ao conectar ao banco de dados: " + e.getMessage());
            }
        }
    }
    
    private void deletarUsuario() {
        String cpf = JOptionPane.showInputDialog(this, "Digite o CPF do usuário a ser deletado:");

        if (cpf == null || cpf.isEmpty()) {
            JOptionPane.showMessageDialog(this, "CPF não pode estar vazio.", "Erro", JOptionPane.ERROR_MESSAGE);
            return;
        }

        Usuario usuario = biblioteca.getUsuarioPorCpf(cpf);

        if (usuario == null) {
            JOptionPane.showMessageDialog(this, "Usuário não encontrado.", "Erro", JOptionPane.ERROR_MESSAGE);
            return;
        }

        int confirmacao = JOptionPane.showConfirmDialog(this, "Você tem certeza que deseja deletar o usuário: " + usuario.getNome() + "?",
                "Confirmação", JOptionPane.YES_NO_OPTION);

        if (confirmacao == JOptionPane.YES_OPTION) {
            // Deletar o usuário
            try {
                biblioteca.getUsuarios().remove(usuario);
                Database database = new Database();
                database.deletarUsuario(usuario);
                JOptionPane.showMessageDialog(this, "Usuário deletado com sucesso.");
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Erro ao deletar usuário: " + e.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    

    
}
