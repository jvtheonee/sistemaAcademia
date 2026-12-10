package academia;

import academia.Aluno;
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
        String sql = "INSERT INTO alunos (cpf, nome, idade) VALUES (?, ?, ?)";
        try (Connection con = ConexaoBD.getConexao();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, aluno.getCpf());
            ps.setString(2, aluno.getNome());
            ps.setInt(3, aluno.getIdade());
            ps.executeUpdate();
        }
    }

    // READ
    public List<Aluno> listar() throws SQLException {
        List<Aluno> alunos = new ArrayList<>();
        String sql = "SELECT cpf, nome, idade FROM alunos ORDER BY nome";
        try (Connection con = ConexaoBD.getConexao();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                alunos.add(new Aluno(rs.getString("cpf"),
                                     rs.getString("nome"),
                                     rs.getInt("idade")));
            }
        }
        return alunos;
    }

    // UPDATE - retorna true se algum registro foi alterado
    public boolean alterar(String cpf, String novoNome, int novaIdade) throws SQLException {
        String sql = "UPDATE alunos SET nome = ?, idade = ? WHERE cpf = ?";
        try (Connection con = ConexaoBD.getConexao();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, novoNome);
            ps.setInt(2, novaIdade);
            ps.setString(3, cpf);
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
