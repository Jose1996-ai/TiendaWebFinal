

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {
    // Constantes para facilitar el mantenimiento (Estándares)
    private static final String URL = "jdbc:mysql://localhost:3306/tienda"; // Revisa el puerto
    private static final String USER = "root";
    private static final String PASS = "123456789"; // Tu contraseña

    public static Connection conectar() throws SQLException {
        Connection con = null;
        try {
            // Cargar el driver (necesario en versiones antiguas, buena práctica en nuevas)
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection(URL, USER, PASS);
        } catch (ClassNotFoundException e) {
            System.out.println("Error: Driver no encontrado.");
        }
        return con;
    }
}
