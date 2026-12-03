package com.example.listdelacompra;

public class Item {
    private String nombre;
    private int cantidad;
    private int imagen;

    public Item() {
        this.nombre = "";
        this.cantidad = 0;
        this.imagen = 0;
    }

    public Item(String nombre, int cantidad, int imagen) {
        this.nombre = nombre;
        this.cantidad = cantidad;
        this.imagen = imagen;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public int getImagen() {
        return imagen;
    }

    public void setImagen(int imagen) {
        this.imagen = imagen;
    }
}
