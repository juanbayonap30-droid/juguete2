package Modelo;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class Producto_DAO {
    private String idProducto;
    private String nomProducto;

    public Producto_DAO(String infoId, String infoProducto) {
        this.idProducto = infoId;
        this.nomProducto = infoProducto;
    }

    public Producto_DAO() {}

    public String getIdProducto() {
        return idProducto;
    }

    public void setIdProducto(String idProducto) {
        this.idProducto = idProducto;
    }

    public String getNombreProducto() {
        return nomProducto;
    }

    public void setNombreProducto(String nomProducto) {
        this.nomProducto = nomProducto;
    }

    // INSERTAR
    public void guardarProducto(Producto_modelo conexionModelo) throws SQLException {
        String sql = "INSERT INTO producto (codigo_id, nombre_producto) VALUES (?, ?)";
        try (Connection con = conexionModelo.hacerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, this.idProducto);
            ps.setString(2, this.nomProducto);
            ps.executeUpdate();
        }
    }

    // BUSCAR POR ID
    public static Producto_DAO buscarProducto(String id, Producto_modelo conexionModelo) throws SQLException {
        String sql = "SELECT codigo_id, nombre_producto FROM producto WHERE codigo_id = ?";
        try (Connection con = conexionModelo.hacerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Producto_DAO(rs.getString("codigo_id"), rs.getString("nombre_producto"));
                }
            }
        }
        return null;
    }

    // LISTAR TODOS
    public static List<Producto_DAO> listarProductos(Producto_modelo conexionModelo) throws SQLException {
        List<Producto_DAO> lista = new ArrayList<>();
        String sql = "SELECT codigo_id, nombre_producto FROM producto";
        try (Connection con = conexionModelo.hacerConexion();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                lista.add(new Producto_DAO(rs.getString("codigo_id"), rs.getString("nombre_producto")));
            }
        }
        return lista;
    }

    // ACTUALIZAR
    public void actualizarProducto(Producto_modelo conexionModelo) throws SQLException {
        String sql = "UPDATE producto SET nombre_producto = ? WHERE codigo_id = ?";
        try (Connection con = conexionModelo.hacerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, this.nomProducto);
            ps.setString(2, this.idProducto);
            int filas = ps.executeUpdate();
            if (filas == 0) throw new SQLException("No se encontró el producto con ID: " + this.idProducto);
        }
    }

    // ELIMINAR
    public static void eliminarProducto(String id, Producto_modelo conexionModelo) throws SQLException {
        String sql = "DELETE FROM producto WHERE codigo_id = ?";
        try (Connection con = conexionModelo.hacerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, id);
            int filas = ps.executeUpdate();
            if (filas == 0) throw new SQLException("No se encontró el producto con ID: " + id);
        }
    }

    @Override
    public String toString() {
        return "ID: " + this.idProducto + " | Nombre: " + this.nomProducto;
    }
}
