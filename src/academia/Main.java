package academia;

import academia.AlunoDAO;
import academia.Aluno;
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
        System.out.print("CPF: ");
        String cpf = sc.nextLine().trim();
        System.out.print("Nome: ");
        String nome = sc.nextLine().trim();
        int idade = lerInt("Idade: ");

        try {
            dao.cadastrar(new Aluno(cpf, nome, idade));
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
        System.out.print("Digite o CPF para alterar: ");
        String cpf = sc.nextLine().trim();
        System.out.print("Novo nome: ");
        String nome = sc.nextLine().trim();
        int idade = lerInt("Nova idade: ");

        if (dao.alterar(cpf, nome, idade))
            System.out.println("Aluno alterado com sucesso!");
        else
            System.out.println("Aluno nao encontrado.");
    }

    private static void excluir() throws SQLException {
        System.out.print("Digite o CPF para excluir: ");
        String cpf = sc.nextLine().trim();

        if (dao.excluir(cpf))
            System.out.println("Aluno excluido com sucesso!");
        else
            System.out.println("Aluno nao encontrado.");
    }

    // Lê um inteiro sem quebrar o programa se o usuário digitar letra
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
}
