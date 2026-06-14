package com.inventario.ventas;

import com.inventario.productos.InventarioService;
import com.inventario.productos.Producto;

import java.time.LocalDate;
import java.util.*;

/** Servicio de Ventas: registra ventas y actualiza el inventario. */
public class VentaService {
    private final InventarioService inventario;
    private final Map<String, Venta> ventas = new LinkedHashMap<>();
    private int correlativo = 1;

    public VentaService(InventarioService inventario) {
        this.inventario = Objects.requireNonNull(inventario);
    }

    /**
     * Registra una venta nueva a partir de una lista de líneas
     * {prodId, cantidad}.
     */
    public Venta registrarVenta(List<Object[]> lineas) {
        String id = String.format("V-%04d", correlativo++);
        Venta venta = new Venta(id, LocalDate.now());

        for (Object[] linea : lineas) {
            String prodId  = (String) linea[0];
            int    cantidad = (int)    linea[1];

            Producto p = inventario.buscarPorId(prodId)
                    .orElseThrow(() -> new NoSuchElementException("Producto no encontrado: " + prodId));

            p.reducirStock(cantidad);
            venta.agregarDetalle(p.getId(), p.getNombre(), cantidad, p.getPrecio());
        }

        ventas.put(id, venta);
        return venta;
    }

    public Optional<Venta> buscarVenta(String id) {
        return Optional.ofNullable(ventas.get(id));
    }

    public List<Venta> listarVentas() {
        return Collections.unmodifiableList(new ArrayList<>(ventas.values()));
    }
}
