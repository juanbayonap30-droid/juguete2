package Modelo;

import Conexion.Conexion;

public class Producto_modelo extends Conexion {
    
    private String id_producto;
    private String nombre_producto;
    
    public Producto_modelo() {
        super();
    }
    
    public Producto_modelo(String infoId , String infoNombre){
        super();
        this.id_producto = infoId;
        this.nombre_producto = infoNombre;
    }

    public String getId_producto() {
        return id_producto;
    }

    public void setId_producto(String id_producto) {
        this.id_producto = id_producto;
    }

    public String getNombre_producto() {
        return nombre_producto;
    }

    public void setNombre_producto(String nombre_producto) {
        this.nombre_producto = nombre_producto;
    }
    
    public String verInfo(){
        String info = "id: " +this.id_producto +" nombre: " +this.nombre_producto;
        return info;
    }
}