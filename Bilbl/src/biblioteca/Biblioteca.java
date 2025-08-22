package biblioteca;

import java.util.*;


public class Biblioteca {
    private List<Livro> livros;
    private List<Emprestimo> emprestimos;
    private List<Usuario> usuarios; 
    static final double Juros = 0.50;
    static final int Dias_Emprestados = 28;


    public Biblioteca() {
    	this.livros = new ArrayList<>();
        this.usuarios = new ArrayList<>();
        this.emprestimos = new ArrayList<>(); 
    }
    public boolean hasUsuariosCadastrados() {
    return !usuarios.isEmpty();
}

    public void adicionarLivro(Livro livro) {
        livros.add(livro);
    }

    public void adicionarUsuario(Usuario usuario) {
        usuarios.add(usuario);
        
        try {
            usuario.salvarNoBanco();
        } catch (Exception e) {
            // Tratar exceção, talvez mostrar uma mensagem
        }
    }

   public boolean emprestarLivro(String titulo, Usuario usuario) {
    for (Livro livro : livros) {
        if (livro.getTitulo().equalsIgnoreCase(titulo) && livro.isDisponivel()) {
            livro.setDisponivel(false);
            Date dataEmprestimo = new Date();
            emprestimos.add(new Emprestimo(livro, usuario, dataEmprestimo, usuario.getCpf()));
            System.out.println("Empréstimo realizado em: " + dataEmprestimo);
            return true;
        }
        Emprestimo novoEmprestimo = new Emprestimo(livro, usuario, new Date(), titulo);
        try {
            novoEmprestimo.salvarNoBanco();
        } catch (Exception e) {
            // Tratar exceção
        }

    }
    return false;
}

public boolean devolucaoLivro(String titulo, int diasDepois) {
    if (diasDepois < 7) {
        System.out.println("O prazo mínimo de empréstimo é de 7 dias.");
        return false;
    } else if (diasDepois > 28) {
        System.out.println("O prazo máximo de empréstimo é de 28 dias.");
        return false;
    }
    
    for (Emprestimo emprestimo : emprestimos) {
        if (emprestimo.getLivro().getTitulo().equalsIgnoreCase(titulo) && emprestimo.getDataDevolucao() == null) {
            emprestimo.setDataDevolucao(new Date());
            emprestimo.getLivro().setDisponivel(true);
            if (diasDepois > Dias_Emprestados) {
                double juros = (diasDepois - Dias_Emprestados) * Juros;
                System.out.println("Juros pelo atraso: R$ " + juros);
            }
            return true;
        }
    }
    return false;
}

    public List<Emprestimo> getEmprestimos() {
        return emprestimos;
    }

    public List<Livro> getLivroDisponivel() {
        List<Livro> livroDisponivel = new ArrayList<>();
        for (Livro livro : livros) {
            if (livro.isDisponivel()) {
                livroDisponivel.add(livro);
            }
        }
        return livroDisponivel;
    }


    public Usuario getUsuarioPorCpf(String cpf) {
        for (Usuario usuario : usuarios) {
            if (usuario.getCpf().equals(cpf)) {
                return usuario;
            }
        }
        return null;
    }
    
    public List<Usuario> getUsuarios() {
        return usuarios;
    }
	public void adicionarEmprestimo(Emprestimo novoEmprestimo) {
		emprestimos.add(novoEmprestimo);
		
	}

}
