package biblioteca;

import java.util.*;

import javax.swing.SwingUtilities;

public class BibliotecaApp {
    private static Biblioteca biblioteca = new Biblioteca();
    private static final int Maximo_Livros = 3;

    public static void main(String[] args) {
    	
        biblioteca.adicionarLivro(new Livro("O Alquimista", 1988, 25.00));
        biblioteca.adicionarLivro(new Livro("A Divina Comédia", 1843, 30.00));
        biblioteca.adicionarLivro(new Livro("Dom Quixote", 1605, 50.00));
        biblioteca.adicionarLivro(new Livro("Frankenstein", 1818, 25.00));
        biblioteca.adicionarLivro(new Livro("1984", 1949, 20.00));
        
        SwingUtilities.invokeLater(() -> {
	        BibliotecaSwing app = new BibliotecaSwing();
	        app.setVisible(true);
	 });
	
        
        Scanner scanner = new Scanner(System.in);
        
        while (true) {
            System.out.println("1. Lista de livros disponíveis");
            System.out.println("2. Pegar Livros");
            System.out.println("3. Devolver Livros");
            System.out.println("4. Lista de Usuários Cadastrados"); // Nova opção
            System.out.println("5. Sair");
             
            int escolher = scanner.nextInt();
            scanner.nextLine();
             
            switch(escolher) {
                case 1:
                    listaLivrosDisponiveis();
                    break;
                case 2:
                    pegarLivros(scanner);
                    break;
                case 3:
                    devolverLivros(scanner);
                    break;
                case 4:
                    listaUsuariosCadastrados(); 
                    break;
                case 5:
                    System.out.println("Saindo...");
                    return;
                default:
                    System.out.println("Não temos essa opção, tente denovo!");
            }
        }
    }
    
    private static void listaLivrosDisponiveis() {
        List<Livro> livroDisponivel = biblioteca.getLivroDisponivel();
        if (livroDisponivel.isEmpty()) {
            System.out.println("Sem livros disponíveis!");
        } else {
            for (Livro livro : livroDisponivel) {
                System.out.println(livro);
            }
        }
    }
    
    private static void pegarLivros(Scanner scanner) {
        List<Livro> livroDisponivel = biblioteca.getLivroDisponivel();
        if (livroDisponivel.isEmpty()) {
            System.out.println("Sem livros disponíveis para pegar.");
            return;
        }

        System.out.println("Você deseja (1) Inserir CPF ou (2) Cadastrar novo usuário?");
        int escolha = scanner.nextInt();
        scanner.nextLine(); 

        Usuario usuario = null;
        
        if (escolha == 1) {
            System.out.println("Digite seu CPF: ");
            String cpf = scanner.nextLine();

            usuario = biblioteca.getUsuarioPorCpf(cpf);

            if (usuario == null) {
                System.out.println("Usuário não encontrado! Deseja se cadastrar? (1) Sim (2) Não");
                int opcaoCadastro = scanner.nextInt();
                scanner.nextLine(); 

                if (opcaoCadastro == 1) {
                    System.out.println("Digite seu nome: ");
                    String nome = scanner.nextLine();
                    System.out.println("Digite seu telefone: ");
                    String telefone = scanner.nextLine();
                    System.out.println("Digite seu endereço: ");
                    String endereco = scanner.nextLine();

                    usuario = new Usuario(nome, telefone, cpf, endereco);
                    biblioteca.adicionarUsuario(usuario);
                    System.out.println("Usuário cadastrado com sucesso.");
                } else {
                    System.out.println("Você optou por não se cadastrar. Processo cancelado.");
                    return;
                }
            } else {
                System.out.println("Usuário encontrado: " + usuario);
                List<Emprestimo> emprestimosUsuario = biblioteca.getEmprestimos()
                    .stream()
                    .filter(e -> e.getUsuario().getCpf().equals(cpf) && e.getDataDevolucao() == null)
                    .toList();

                if (!emprestimosUsuario.isEmpty()) {
                    System.out.println("Empréstimos atuais deste usuário:");
                    for (Emprestimo emprestimo : emprestimosUsuario) {
                        System.out.println(emprestimo);
                    }
                } else {
                    System.out.println("Este usuário não tem empréstimos pendentes.");
                }
            }
        } else if (escolha == 2) {
            System.out.println("Cadastro de novo usuário:");
            System.out.println("Digite seu nome: ");
            String nome = scanner.nextLine();
            System.out.println("Digite seu telefone: ");
            String telefone = scanner.nextLine();
            System.out.println("Digite seu CPF: ");
            String cpf = scanner.nextLine();
            System.out.println("Digite seu endereço: ");
            String endereco = scanner.nextLine();

            usuario = new Usuario(nome, telefone, cpf, endereco);
            biblioteca.adicionarUsuario(usuario);
            System.out.println("Usuário cadastrado com sucesso.");
        } else {
            System.out.println("Opção inválida. Processo cancelado.");
            return;
        }

        System.out.println("Livros disponíveis para pegar: ");
        for (int i = 0; i < livroDisponivel.size(); i++) {
            System.out.println((i + 1) + ". " + livroDisponivel.get(i));
        }

        List<Livro> emprestar = new ArrayList<>();
        for (int i = 0; i < Maximo_Livros; i++) {
            System.out.println("Digite o número do livro que você quer pegar (0 PARA SAIR): ");
            int numLivro = scanner.nextInt();
            scanner.nextLine();

            if (numLivro == 0) break;

            if (numLivro < 1 || numLivro > livroDisponivel.size()) {
                System.out.println("Número do livro está inválido!");
                continue;
            }

            Livro livro = livroDisponivel.get(numLivro - 1);
            if (biblioteca.emprestarLivro(livro.getTitulo(), usuario)) {
                emprestar.add(livro);
                System.out.println("Emprestado: " + livro);
            } else {
                System.out.println("O livro não está disponível!");
            }
        }
    }

    private static void devolverLivros(Scanner scanner) {
        List<Emprestimo> emprestimos = biblioteca.getEmprestimos();
        if (emprestimos.isEmpty()) {
            System.out.println("Sem livros para devolver!");
            return;
        }
        
        System.out.println("Livros emprestados: ");
        for (int i = 0; i < emprestimos.size(); i++) {
            System.out.println((i + 1) + ". " + emprestimos.get(i));
        }
        
        System.out.println("Digite o número do livro que deseja devolver:");
        int numLivro = scanner.nextInt();
        scanner.nextLine();
        
        if (numLivro < 1 || numLivro > emprestimos.size()) {
            System.out.println("Número de livros inválido!");
            return;
        }
        
        Emprestimo emprestimo = emprestimos.get(numLivro - 1);
        System.out.println("Digite quantos dias passou com o livro: ");
        int dias = scanner.nextInt();
        scanner.nextLine();
        
        if (biblioteca.devolucaoLivro(emprestimo.getLivro().getTitulo(), dias)) {
            emprestimos.remove(emprestimo);
            System.out.println("Devolvido: " + emprestimo.getLivro());
        } else {
            System.out.println("ERRO AO DEVOLVER O LIVRO!!!");
        }
    }

   
    private static void listaUsuariosCadastrados() {
        List<Usuario> usuarios = biblioteca.getUsuarios(); 
        if (usuarios.isEmpty()) {
            System.out.println("Sem usuários cadastrados!");
        } else {
            for (Usuario usuario : usuarios) {
                System.out.println(usuario);
            }
        }
    }
}
