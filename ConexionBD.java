package persistencia;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;

// Prueba una conexión
public class ConexionBD {
    private static final String URL = "jdbc:sqlite:cafeteria.db";

    public String probarConexion() {
        // Connection y Statement se cierran automáticamente
        try (Connection conn = DriverManager.getConnection(URL);
             Statement st = conn.createStatement()) {
            st.execute("CREATE TABLE IF NOT EXISTS pedidos ("
                     + "id INTEGER PRIMARY KEY AUTOINCREMENT, "
                     + "total REAL, total_final REAL)");
            return "Conexión a la base de datos exitosa (SQLite).";
        } catch (SQLException e) {
            return "ERROR de conexión a la BD: " + e.getMessage()
                 + "\n(Verifique que el driver sqlite-jdbc esté en el classpath)";
        }
    }

    // Guarda el pedido y devuelve mensaje de estado
    public String guardarPedido(double total, double totalFinal) {
        String sql = "INSERT INTO pedidos(total, total_final) VALUES (?, ?)";
        try (Connection conn = DriverManager.getConnection(URL);
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setDouble(1, total);
            ps.setDouble(2, totalFinal);
            ps.executeUpdate();
            return "Pedido guardado en la BD.";
        } catch (SQLException e) {
            return "No se pudo guardar el pedido: " + e.getMessage();
        }
    }
}
