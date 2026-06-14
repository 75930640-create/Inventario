package com.inventario.productos;

import java.util.*;

/** Servicio CRUD para gestión de inventario. */
public class InventarioService {
    private final Map<String, Producto> catalogo = new LinkedHashMap<>();

    public void agregarProducto(Producto p) {
        if (catalogo.containsKey(p.getId())) {
            throw new IllegalArgumentException("Ya existe un producto con id: " + p.getId());
        }
        catalogo.put(p.getId(), p);
    }

    public Optional<Producto> buscarPorId(String id) {
        return Optional.ofNullable(catalogo.get(id));
    }

    public List<Producto> listarTodos() {
        return Collections.unmodifiableList(new ArrayList<>(catalogo.values()));
    }

    public List<Producto> productosConStockBajo(int umbral) {
        List<Producto> resultado = new ArrayList<>();
        for (Producto p : catalogo.values()) {
            if (p.getStock() <= umbral) resultado.add(p);
        }
        return resultado;
    }

    public void eliminarProducto(String id) {
        if (catalogo.remove(id) == null) {
            throw new NoSuchElementException("Producto no encontrado: " + id);
        }
    }
}
