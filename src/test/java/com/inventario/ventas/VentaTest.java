package com.inventario.ventas;

import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import static org.junit.jupiter.api.Assertions.*;

class VentaTest {

    @Test
    void testAgregarDetalleCalculaTotal() {
        Venta venta = new Venta("V-001", LocalDate.now());
        venta.agregarDetalle("P01", "Laptop", 2, 3500.00);
        assertEquals(7000.00, venta.getTotal(), 0.001);
    }

    @Test
    void testDesglosIGV() {
        Venta venta = new Venta("V-002", LocalDate.now());
        venta.agregarDetalle("P02", "Mouse", 1, 118.0); // 118 incluye IGV
        double base = venta.getSubtotalBase();
        double igv  = venta.getMontoIGV();
        assertEquals(118.0, base + igv, 0.001);
        assertEquals(18.0 / 118.0, igv / venta.getTotal(), 0.001);
    }

    @Test
    void testCantidadNegativaLanzaExcepcion() {
        Venta venta = new Venta("V-003", LocalDate.now());
        assertThrows(IllegalArgumentException.class,
                () -> venta.agregarDetalle("P03", "Teclado", -1, 50.0));
    }

    @Test
    void testDetallesInmutables() {
        Venta venta = new Venta("V-004", LocalDate.now());
        venta.agregarDetalle("P04", "Monitor", 1, 900.0);
        assertThrows(UnsupportedOperationException.class,
                () -> venta.getDetalles().clear());
    }
}
