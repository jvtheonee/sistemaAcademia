package academia;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

// Único lugar do sistema que conhece os dados de acesso ao banco
public class ConexaoBD {
    private static final String URL = "jdbc:mysql://localhost:3306/academia";
    private static final String USUARIO = "root";
    private static final String SENHA = ""; // ajuste conforme o seu MySQL

    public static Connection getConexao() throws SQLException {
        return DriverManager.getConnection(URL, USUARIO, SENHA);
    }
}
