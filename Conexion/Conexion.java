
package Conexion;

import java.sql.*;

public class Conexion {
    Connection conex;
    String url= "jdbc:mysql://127.0.0.1:3306/juguete";
    String usuario  = "root";
    String clave = "";
    
    public Conexion() {
        
        this.conex = null;
        
        try {
            conex = DriverManager.getConnection(this.url, this.usuario, this.clave);
            System.out.println("Conexion exitosa...");
            
        } catch (SQLException e) {
            System.out.println("Error:: " + e);
        }    
    }
    public Connection hacerConexion() throws SQLException {
        this.conex = DriverManager.getConnection(this.url, this.usuario, this.clave);
        System.out.println("Conexion exitosa...");
        return this.conex;
    }

    public void cerrarConexion() throws SQLException {
        if (this.conex != null && !this.conex.isClosed()) {
            this.conex.close();
            System.out.println("Conexion finalizada...");
        }
    }

    public void consultarInf() throws SQLException {
        String textoSql = "SELECT * FROM estudiante";
        try (PreparedStatement consulta = this.conex.prepareStatement(textoSql);
             ResultSet resultado = consulta.executeQuery()) {
            while (resultado.next()) {
                System.out.println("Fila: " + resultado.getString(1));
            }
        }
        System.out.println("Se ejecuto metodo de Consultar Información");
    }
    
    public void consultarProducto() throws SQLException {
        String textoSql = "SELECT codigo_id, nom_producto FROM producto";

        if (this.conex == null || this.conex.isClosed()) {
            this.hacerConexion();
        }

        try (PreparedStatement consultaSql = this.conex.prepareStatement(textoSql);
             ResultSet resultado = consultaSql.executeQuery()) {
            while (resultado.next()) {
                String id = resultado.getString("codigo_id");
                String nombre = resultado.getString("nom_producto");
                System.out.println("Codigo: " + id);
                System.out.println("Nombre: " + nombre);
            }
        }
    }
}
