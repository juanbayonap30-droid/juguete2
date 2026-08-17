package juguete;

import Controlador.Producto_controller;
import Modelo.Producto_modelo;
import Vista.Producto_vista;
import javax.swing.SwingUtilities;

public class Juguete {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            Producto_modelo modelo = new Producto_modelo();
            Producto_vista vista = new Producto_vista();
            Producto_controller controlador = new Producto_controller(modelo, vista);
            controlador.iniciar();
        });
    }
}
