package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexao {

    private static final String URL =
        "jdbc:mysql://localhost:3306/suporte_tecnico?useSSL=false&serverTimezone=UTC";

    private static final String USER = "suporte";
    private static final String PASSWORD = "suporte123";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
