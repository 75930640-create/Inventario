package com.inventario.productos;

import java.util.Objects;

/** Entidad Producto del inventario. */
public class Producto {
    private final String id;
    private String nombre;
    private double precio;
    private int stock;

    public Producto(String id, String nombre, double precio, int stock) {
        this.id     = Objects.requireNonNull(id, "ID no puede ser nulo");
        this.nombre = Objects.requireNonNull(nombre, "Nombre no puede ser nulo");
        setPrecio(precio);
        setStock(stock);
    }

    public String getId()    { return id; }
    public String getNombre(){ return nombre; }
    public double getPrecio(){ return precio; }
    public int getStock()    { return stock; }

    public void setNombre(String nombre) { this.nombre = Objects.requireNonNull(nombre); }

    public void setPrecio(double precio) {
        if (precio < 0) throw new IllegalArgumentException("Precio inválido: " + precio + ". Debe ser >= 0.");
        this.precio = precio;
    }

    public void setStock(int stock) {
        if (stock < 0) throw new IllegalArgumentException("El stock no puede ser negativo.");
        this.stock = stock;
    }

    public void reducirStock(int cantidad) {
        if (cantidad > stock) throw new IllegalStateException("Stock insuficiente.");
        this.stock -= cantidad;
    }

    @Override
    public String toString() {
        return String.format("[%s] %s — Precio: $%.2f | Stock: %d", id, nombre, precio, stock);
    }
}
