package Vista;

import Modelo.Producto_DAO;
import java.awt.*;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class Producto_vista extends JFrame {

   
    public interface Listener {
        void onAgregar(String id, String nombre);
        void onBuscar(String id);
        void onEditar(String id, String nuevoNombre);
        void onEliminar(String id);
        void onListar();
    }

    private Listener listener;

    public Producto_vista() {
        setTitle("Gestión de Productos");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(400, 320);
        setLocationRelativeTo(null);
        setResizable(false);
        buildUI();
    }

    public void setListener(Listener l) {
        this.listener = l;
    }

    private void buildUI() {
        JPanel panel = new JPanel(new GridLayout(5, 1, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(30, 60, 30, 60));

        JButton btnAgregar  = new JButton("Agregar producto");
        JButton btnBuscar   = new JButton("Buscar producto");
        JButton btnEditar   = new JButton("Editar producto");
        JButton btnEliminar = new JButton("Eliminar producto");
        JButton btnListar   = new JButton("Listar todos");

        btnAgregar.addActionListener(e -> dialogAgregar());
        btnBuscar.addActionListener(e  -> dialogBuscar());
        btnEditar.addActionListener(e  -> dialogEditar());
        btnEliminar.addActionListener(e -> dialogEliminar());
        btnListar.addActionListener(e  -> { if (listener != null) listener.onListar(); });

        panel.add(btnAgregar);
        panel.add(btnBuscar);
        panel.add(btnEditar);
        panel.add(btnEliminar);
        panel.add(btnListar);

        add(panel);
    }

    

    private void dialogAgregar() {
        JTextField txtId     = new JTextField();
        JTextField txtNombre = new JTextField();
        Object[] fields = {"Código:", txtId, "Nombre:", txtNombre};

        int r = JOptionPane.showConfirmDialog(this, fields, "Agregar producto",
                JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
        if (r == JOptionPane.OK_OPTION && listener != null) {
            listener.onAgregar(txtId.getText().trim(), txtNombre.getText().trim());
        }
    }

    private void dialogBuscar() {
        String id = JOptionPane.showInputDialog(this, "Ingrese el código:", "Buscar producto",
                JOptionPane.PLAIN_MESSAGE);
        if (id != null && listener != null) {
            listener.onBuscar(id.trim());
        }
    }

    private void dialogEditar() {
        String id = JOptionPane.showInputDialog(this, "Ingrese el código a editar:", "Editar producto",
                JOptionPane.PLAIN_MESSAGE);
        if (id == null) return;
        JTextField txtNuevo = new JTextField();
        Object[] fields = {"Nuevo nombre:", txtNuevo};
        int r = JOptionPane.showConfirmDialog(this, fields, "Editar producto",
                JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
        if (r == JOptionPane.OK_OPTION && listener != null) {
            listener.onEditar(id.trim(), txtNuevo.getText().trim());
        }
    }

    private void dialogEliminar() {
        String id = JOptionPane.showInputDialog(this, "Ingrese el código a eliminar:", "Eliminar producto",
                JOptionPane.PLAIN_MESSAGE);
        if (id != null && listener != null) {
            listener.onEliminar(id.trim());
        }
    }

    

    public void mostrarProducto(Producto_DAO p) {
        if (p == null) {
            JOptionPane.showMessageDialog(this, "Producto no encontrado.", "Buscar", JOptionPane.WARNING_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(this,
                    "Código: " + p.getIdProducto() + "\nNombre: " + p.getNombreProducto(),
                    "Producto encontrado", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    public void mostrarLista(List<Producto_DAO> lista) {
        String[] cols = {"Código", "Nombre"};
        DefaultTableModel model = new DefaultTableModel(cols, 0);
        for (Producto_DAO p : lista) {
            model.addRow(new Object[]{p.getIdProducto(), p.getNombreProducto()});
        }
        JTable tabla = new JTable(model);
        tabla.setEnabled(false);
        JScrollPane scroll = new JScrollPane(tabla);
        scroll.setPreferredSize(new Dimension(350, 200));
        JOptionPane.showMessageDialog(this, scroll, "Lista de productos", JOptionPane.PLAIN_MESSAGE);
    }

    public void mostrarMensaje(String msg) {
        JOptionPane.showMessageDialog(this, msg, "Información", JOptionPane.INFORMATION_MESSAGE);
    }

    public void mostrarError(String msg) {
        JOptionPane.showMessageDialog(this, msg, "Error", JOptionPane.ERROR_MESSAGE);
    }
}
