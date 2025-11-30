package modelo;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import java.sql.SQLException;

import javax.swing.JOptionPane;

public class ConexionBD {
    private static final String URL = "jdbc:mysql://localhost:3306/";
    private static final String DB = "gestion_clientes";
    private static final String USER = "root";
    private static final String PASSWORD = "";

    public static Connection getConnection() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection conn = DriverManager.getConnection(URL + DB, USER, PASSWORD);
            return conn;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error de conexión: " + e.getMessage());
            return null;
        }
    }

    public static void inicializarBD() {
        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
                Statement stmt = conn.createStatement()) {

            stmt.executeUpdate("CREATE DATABASE IF NOT EXISTS gestion_clientes");
            stmt.executeUpdate("USE gestion_clientes");
            stmt.executeUpdate("CREATE TABLE IF NOT EXISTS clientes (" +
                    "id INT AUTO_INCREMENT PRIMARY KEY," +
                    "nombre VARCHAR(50)," +
                    "apellidos VARCHAR(80)," +
                    "email VARCHAR(100))");

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error inicializando BD: " + e.getMessage());
        }
    }
}