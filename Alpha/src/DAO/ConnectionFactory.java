package DAO; // Crie um novo pacote 'dao'

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectionFactory {
    // Defina suas credenciais aqui
    private static final String URL = "C:\\Users\\gabriel\\OneDrive\\Área de Trabalho\\bancodedadosarquivo";
    private static final String USER = "root"; // EX: root
    private static final String PASSWORD = "Cabuto27$"; // EX: 123456

    // Método para obter uma nova conexão com o banco de dados
    public static Connection getConnection() throws SQLException {
        try {
            // Garante que o driver JDBC é carregado (opcional em versões recentes)
            Class.forName("com.mysql.cj.jdbc.Driver");
            return DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (ClassNotFoundException e) {
            System.err.println("Driver JDBC não encontrado.");
            throw new SQLException("Erro ao carregar o driver JDBC.", e);
        }
    }

    // Método utilitário para fechar a conexão
    public static void closeConnection(Connection conn) {
        if (conn != null) {
            try {
                conn.close();
            } catch (SQLException e) {
                System.err.println("Erro ao fechar a conexão: " + e.getMessage());
            }
        }
    }
}