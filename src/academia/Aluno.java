package academia;

public class Aluno {
    private String cpf;   // String em vez de int (CPF pode ter zero à esquerda)
    private String nome;
    private int idade;
    private String email;
    private String telefone;

    public Aluno(String cpf, String nome, int idade, String email, String telefone) {
        this.cpf = cpf;
        this.nome = nome;
        this.idade = idade;
        this.email = email;
        this.telefone = telefone;
    }

    // Sem setNome e sem setCpf: nome e CPF não mudam depois do cadastro
    public String getCpf() { return cpf; }
    public String getNome() { return nome; }
    public int getIdade() { return idade; }
    public String getEmail() { return email; }
    public String getTelefone() { return telefone; }

    public void setIdade(int idade) { this.idade = idade; }
    public void setEmail(String email) { this.email = email; }
    public void setTelefone(String telefone) { this.telefone = telefone; }

    @Override
    public String toString() {
        return "CPF: " + cpf + " | Nome: " + nome + " | Idade: " + idade
                + " | Email: " + email + " | Telefone: " + telefone;
    }
}