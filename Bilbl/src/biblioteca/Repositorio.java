package biblioteca;

import java.sql.SQLException;
import java.util.Date;
import java.util.List;

public interface Repositorio {
	void addEmprestimo(Emprestimo emprestimo) throws Exception;
	boolean usuarioExiste(String cpf) throws Exception;
	void addUsuario(Usuario usuario) throws Exception;
	List<Livro> listarLivros() throws Exception, Exception;
	void deletarUsuario(Usuario usuario) throws Exception;
	void adddLivro(Livro livro) throws Exception;
	boolean livroExiste(String titulo) throws Exception;
	
}
