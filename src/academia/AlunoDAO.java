package academia;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

// DAO (Data Access Object): classe responsável só por conversar com a tabela alunos
public class AlunoDAO {

    // CREATE
    public void cadastrar(Aluno aluno) throws SQLException {
        String sql = "INSERT INTO alunos (cpf, nome, idade, email, telefone) VALUES (?, ?, ?, ?, ?)";
        try (Connection con = ConexaoBD.getConexao();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, aluno.getCpf());
            ps.setString(2, aluno.getNome());
            ps.setInt(3, aluno.getIdade());
            ps.setString(4, aluno.getEmail());
            ps.setString(5, aluno.getTelefone());
            ps.executeUpdate();
        }
    }

    // READ
    public List<Aluno> listar() throws SQLException {
        List<Aluno> alunos = new ArrayList<>();
        String sql = "SELECT cpf, nome, idade, email, telefone FROM alunos ORDER BY nome";
        try (Connection con = ConexaoBD.getConexao();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                alunos.add(new Aluno(rs.getString("cpf"),
                                     rs.getString("nome"),
                                     rs.getInt("idade"),
                                     rs.getString("email"),
                                     rs.getString("telefone")));
            }
        }
        return alunos;
    }

    // UPDATE - não mexe no nome; retorna true se algum registro foi alterado
    public boolean atualizar(String cpf, int novaIdade, String novoEmail, String novoTelefone) throws SQLException {
        String sql = "UPDATE alunos SET idade = ?, email = ?, telefone = ? WHERE cpf = ?";
        try (Connection con = ConexaoBD.getConexao();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, novaIdade);
            ps.setString(2, novoEmail);
            ps.setString(3, novoTelefone);
            ps.setString(4, cpf);
            return ps.executeUpdate() > 0;
        }
    }

    // DELETE - retorna true se algum registro foi removido
    public boolean excluir(String cpf) throws SQLException {
        String sql = "DELETE FROM alunos WHERE cpf = ?";
        try (Connection con = ConexaoBD.getConexao();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, cpf);
            return ps.executeUpdate() > 0;
        }
    }
}