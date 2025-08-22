package biblioteca;

public class Livro {
	private String titulo;
	private int ano;
	private double preco;
	private boolean disponivel;
	
	public Livro(String titulo, int ano, double preco) {
		super();
		this.titulo = titulo;
		this.ano = ano;
		this.preco = preco;
		this.disponivel = true;
	}

	public String getTitulo() {
		return titulo;
	}

	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}

	public int getAno() {
		return ano;
	}

	public void setAno(int ano) {
		this.ano = ano;
	}

	public double getPreco() {
		return preco;
	}

	public void setPreco(double preco) {
		this.preco = preco;
	}

	public boolean isDisponivel() {
		return disponivel;
	}

	public void setDisponivel(boolean disponivel) {
		this.disponivel = disponivel;
	}

	@Override
	public String toString() {
		return "Livro [titulo=" + titulo + ", ano=" + ano + ", preço=" + preco + " ]";
	}
	
	
	
	

}
