package biblioteca;



public class Usuario{
    private String nome;
    private String telefone;
    private String cpf;
    private String endereco;

    public Usuario(String nome, String telefone, String cpf, String endereco) {
        this.nome = nome;
        this.telefone = telefone;
        this.cpf = cpf;
        this.endereco = endereco;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public String getEndereco() {
        return endereco;
    }

    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }
    
    public void salvarNoBanco() throws Exception {
        Database database = new Database();
        database.addUsuario(this);
    }

    @Override
    public String toString() {
        return "Usuário: " + nome + ", Telefone: " + telefone + ", CPF: " + cpf + ", Endereço: " + endereco;
    }
}
