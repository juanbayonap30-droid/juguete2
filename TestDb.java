import Conexion.Conexion;
import java.sql.SQLException;

public class TestDb {
    public static void main(String[] args) {
        System.out.println("Testing DB Connection...");
        try {
            Conexion c = new Conexion();
            c.hacerConexion();
            System.out.println("Connection test completed.");
        } catch (SQLException e) {
            System.out.println("SQLException: " + e.getMessage());
        }
    }
}
