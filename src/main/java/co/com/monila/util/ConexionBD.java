package co.com.monila.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Entrega conexiones JDBC a la base de datos MySQL "monila".
 * Los datos de acceso se pueden cambiar con variables de entorno
 * (MONILA_DB_URL, MONILA_DB_USER, MONILA_DB_PASS) sin tocar el código.
 */
public final class ConexionBD {

    private static final String URL = valor("MONILA_DB_URL",
            "jdbc:mysql://localhost:3306/monila?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=America/Bogota");
    private static final String USUARIO = valor("MONILA_DB_USER", "root");
    private static final String CLAVE = valor("MONILA_DB_PASS", "root");

    private ConexionBD() { }

    public static Connection obtener() throws SQLException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new SQLException("No se encontró el driver JDBC de MySQL.", e);
        }
        return DriverManager.getConnection(URL, USUARIO, CLAVE);
    }

    private static String valor(String variable, String porDefecto) {
        String v = System.getenv(variable);
        return (v == null || v.isBlank()) ? porDefecto : v;
    }
}
