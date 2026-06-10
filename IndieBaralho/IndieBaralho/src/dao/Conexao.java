package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexao {

    private static Connection con = null;

    // Este é o método exato que o seu ProdutoDAO chama (com 'x')
    public static Connection getConexao() {
        if (con == null) {
            String url = "jdbc:mariadb://localhost:3306/IndieBaralho";
            String usuario = "maju";
            String senha = "maju123";

            try {
                Class.forName("org.mariadb.jdbc.Driver");
                con = DriverManager.getConnection(url, usuario, senha);
            } catch (ClassNotFoundException e) {
                System.err.println("Driver não encontrado: " + e.getMessage());
            } catch (SQLException e) {
                System.err.println("Deu erro no SQL: " + e.getMessage());
            }
        }
        return con;
    }
    public static Connection getConection() {
        return getConexao();
    }
}