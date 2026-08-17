package Controlador;

import Modelo.Producto_DAO;
import Modelo.Producto_modelo;
import Vista.Producto_vista;
import java.sql.SQLException;
import java.util.List;

public class Producto_controller implements Producto_vista.Listener {

    private final Producto_modelo modelo;
    private final Producto_vista vista;

    public Producto_controller(Producto_modelo modelo, Producto_vista vista) {
        this.modelo = modelo;
        this.vista = vista;
    }

    public void iniciar() {
        this.vista.setListener(this);
        vista.setVisible(true);
    }

    @Override
    public void onAgregar(String id, String nombre) {
        if (id.isEmpty() || nombre.isEmpty()) {
            vista.mostrarError("El código y el nombre no pueden estar vacíos.");
            return;
        }
        try {
            new Producto_DAO(id, nombre).guardarProducto(modelo);
            vista.mostrarMensaje("Producto guardado correctamente.");
        } catch (SQLException e) {
            vista.mostrarError("Error al guardar: " + e.getMessage());
        }
    }

    @Override
    public void onBuscar(String id) {
        if (id.isEmpty()) { vista.mostrarError("Ingrese un código."); return; }
        try {
            Producto_DAO p = Producto_DAO.buscarProducto(id, modelo);
            vista.mostrarProducto(p);
        } catch (SQLException e) {
            vista.mostrarError("Error al buscar: " + e.getMessage());
        }
    }

    @Override
    public void onEditar(String id, String nuevoNombre) {
        if (id.isEmpty() || nuevoNombre.isEmpty()) {
            vista.mostrarError("El código y el nuevo nombre no pueden estar vacíos.");
            return;
        }
        try {
            Producto_DAO p = Producto_DAO.buscarProducto(id, modelo);
            if (p == null) { vista.mostrarError("Producto no encontrado."); return; }
            p.setNombreProducto(nuevoNombre);
            p.actualizarProducto(modelo);
            vista.mostrarMensaje("Producto actualizado correctamente.");
        } catch (SQLException e) {
            vista.mostrarError("Error al editar: " + e.getMessage());
        }
    }

    @Override
    public void onEliminar(String id) {
        if (id.isEmpty()) { vista.mostrarError("Ingrese un código."); return; }
        try {
            Producto_DAO p = Producto_DAO.buscarProducto(id, modelo);
            if (p == null) { vista.mostrarError("Producto no encontrado."); return; }
            int conf = javax.swing.JOptionPane.showConfirmDialog(vista,
                    "¿Eliminar \"" + p.getNombreProducto() + "\"?", "Confirmar",
                    javax.swing.JOptionPane.YES_NO_OPTION);
            if (conf == javax.swing.JOptionPane.YES_OPTION) {
                Producto_DAO.eliminarProducto(id, modelo);
                vista.mostrarMensaje("Producto eliminado correctamente.");
            }
        } catch (SQLException e) {
            vista.mostrarError("Error al eliminar: " + e.getMessage());
        }
    }

    @Override
    public void onListar() {
        try {
            List<Producto_DAO> lista = Producto_DAO.listarProductos(modelo);
            vista.mostrarLista(lista);
        } catch (SQLException e) {
            vista.mostrarError("Error al listar: " + e.getMessage());
        }
    }
}
