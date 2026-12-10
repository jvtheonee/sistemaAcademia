package academia;

public class Aluno {
    private String cpf;   // String em vez de int (CPF pode ter zero à esquerda)
    private String nome;
    private int idade;

    public Aluno(String cpf, String nome, int idade) {
        this.cpf = cpf;
        this.nome = nome;
        this.idade = idade;
    }

    public String getCpf() { return cpf; }
    public String getNome() { return nome; }
    public int getIdade() { return idade; }

    public void setNome(String nome) { this.nome = nome; }
    public void setIdade(int idade) { this.idade = idade; }

    @Override
    public String toString() {
        return "CPF: " + cpf + " | Nome: " + nome + " | Idade: " + idade;
    }
}
