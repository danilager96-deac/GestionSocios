package dao;

import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class ConexionBD {
    private static Connection conexion;

    public static Connection getConexion() throws SQLException {
        if (conexion == null || conexion.isClosed()) {
            try (InputStream in = ConexionBD.class.getResourceAsStream("/db.properties")) {
                Properties p = new Properties();
                p.load(in);
                String url = p.getProperty("db.url");
                String user = p.getProperty("db.user");
                String pass = p.getProperty("db.password");
                conexion = DriverManager.getConnection(url, user, pass);
            } catch (Exception e) {
                throw new SQLException("Error leyendo db.properties", e);
            }
        }
        return conexion;
    }

    public static void cerrarConexion() {
        try {
            if (conexion != null && !conexion.isClosed()) conexion.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
