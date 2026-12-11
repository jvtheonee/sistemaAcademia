package academia;

import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static final Scanner sc = new Scanner(System.in);
    private static final AlunoDAO dao = new AlunoDAO();

    public static void main(String[] args) {
        int opcao;
        do {
            System.out.println("\n===== CADASTRO DE ALUNOS =====");
            System.out.println("1 - Cadastrar aluno");
            System.out.println("2 - Listar alunos");
            System.out.println("3 - Atualizar aluno");
            System.out.println("4 - Excluir aluno");
            System.out.println("0 - Sair");
            opcao = lerInt("Escolha: ");

            try {
                switch (opcao) {
                    case 1 -> cadastrar();
                    case 2 -> listar();
                    case 3 -> atualizar();
                    case 4 -> excluir();
                    case 0 -> System.out.println("Saindo...");
                    default -> System.out.println("Opção inválida.");
                }
            } catch (SQLException e) {
                System.out.println("Erro no banco de dados: " + e.getMessage());
            }
        } while (opcao != 0);
    }

    private static void cadastrar() throws SQLException {
        String cpf = lerCpf("CPF (11 números): ");
        System.out.print("Nome: ");
        String nome = sc.nextLine().trim();
        int idade = lerIdade("Idade: ");
        System.out.print("Email: ");
        String email = sc.nextLine().trim();
        String telefone = lerTelefone("Telefone (DDD + número, só números): ");

        try {
            dao.cadastrar(new Aluno(cpf, nome, idade, email, telefone));
            System.out.println("Aluno cadastrado com sucesso!");
        } catch (SQLException e) {
            // SQLState "23..." = violação de restrição (aqui, CPF repetido na chave primária)
            if (e.getSQLState() != null && e.getSQLState().startsWith("23")) {
                System.out.println("Já existe um aluno com esse CPF.");
            } else {
                throw e;
            }
        }
    }

    private static void listar() throws SQLException {
        List<Aluno> lista = dao.listar();
        if (lista.isEmpty()) {
            System.out.println("Nenhum aluno cadastrado.");
            return;
        }
        System.out.println("\n--- LISTA DE ALUNOS ---");
        for (Aluno a : lista) {
            System.out.println(a);
        }
    }

    private static void atualizar() throws SQLException {
        String cpf = lerCpf("Digite o CPF para atualizar (11 números): ");
        int idade = lerIdade("Nova idade: ");
        System.out.print("Novo email: ");
        String email = sc.nextLine().trim();
        String telefone = lerTelefone("Novo telefone (DDD + número, só números): ");

        if (dao.atualizar(cpf, idade, email, telefone))
            System.out.println("Aluno alterado com sucesso!");
        else
            System.out.println("Aluno nao encontrado.");
    }

    private static void excluir() throws SQLException {
        String cpf = lerCpf("Digite o CPF para excluir (11 números): ");

        if (dao.excluir(cpf))
            System.out.println("Aluno excluido com sucesso!");
        else
            System.out.println("Aluno nao encontrado.");
    }

    // ---------- Leitura com validação (repete a pergunta até a entrada ser válida) ----------

    // Inteiro qualquer (usado no menu)
    private static int lerInt(String msg) {
        while (true) {
            System.out.print(msg);
            try {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Digite um número válido.");
            }
        }
    }

    // Idade: só número inteiro, entre 1 e 120
    private static int lerIdade(String msg) {
        while (true) {
            int idade = lerInt(msg);
            if (idade >= 1 && idade <= 120) {
                return idade;
            }
            System.out.println("Idade inválida. Digite um valor entre 1 e 120.");
        }
    }

    // CPF: exatamente 11 dígitos, sem letras, pontos ou traços
    private static String lerCpf(String msg) {
        while (true) {
            System.out.print(msg);
            String cpf = sc.nextLine().trim();
            if (cpf.matches("\\d{11}")) {
                return cpf;
            }
            System.out.println("CPF inválido. Digite exatamente 11 números, sem letras, pontos ou traços.");
        }
    }

    // Telefone: 10 ou 11 dígitos (DDD + número), só números
    private static String lerTelefone(String msg) {
        while (true) {
            System.out.print(msg);
            String telefone = sc.nextLine().trim();
            if (telefone.matches("\\d{10,11}")) {
                return telefone;
            }
            System.out.println("Telefone inválido. Digite 10 ou 11 números (DDD + número), sem letras ou símbolos.");
        }
    }
}