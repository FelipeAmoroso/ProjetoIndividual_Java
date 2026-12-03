package school.sptech;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexaoBD {

    private static final String URL = "jdbc:mysql://localhost:3306/gestao_funcionarios?useSSL=false&allowPublicKeyRetrieval=true";
    private static final String USUARIO = "aluno";
    private static final String SENHA = "sptech";

    public static Connection getConexao() throws SQLException {
        return DriverManager.getConnection(URL, USUARIO, SENHA);
    }
}
