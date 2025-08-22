package biblioteca;

import java.util.Date;

public class Emprestimo {
 
    private Livro livro;
    private Usuario usuario;
    private Date dataEmprestimo;
    private Date dataDevolucao;
    private String cpf;

    public Emprestimo(Livro livro, Usuario usuario, Date dataEmprestimo, String cpf) {
        this.livro = livro;
        this.usuario = usuario;
        this.dataEmprestimo = dataEmprestimo;
        this.cpf = cpf;
    }

    public Livro getLivro() {
        return livro;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public Date getDataEmprestimo() {
        return dataEmprestimo;
    }

    public Date getDataDevolucao() {
        return dataDevolucao;
    }

    public void setDataDevolucao(Date dataDevolucao) {
        this.dataDevolucao = dataDevolucao;
    }
    
    public void salvarNoBanco() throws Exception {
        Database database = new Database();
        database.addEmprestimo(this);
    }
    
    public void atualizarDataDevolucaoNoBanco() throws Exception {
        Database database = new Database();
        database.atualizarDataDevolucao(usuario.getCpf(), dataDevolucao); // Use existing attributes for the update
    }
   
    

    public String getCpf() {
		return cpf;
	}

	public void setCpf(String cpf) {
		this.cpf = cpf;
	}

	@Override
    public String toString() {
        return livro + " emprestado para " + usuario + " desde " + dataEmprestimo + (dataDevolucao != null ? " até " + dataDevolucao : "" + "cpf" + cpf);
    }
}
