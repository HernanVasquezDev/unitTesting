package com.generation;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ProductoTest {

    @Test
    void asignacionPrecios() {
        Producto producto = new Producto("Borrador", 500, 50);

        double precio = producto.getPrecio();

        assertEquals(500, precio);
    }

    @Test
    void validarStock(){
        Producto producto = new Producto("Cuaderno", 5000, 5);

        assertTrue(producto.estaDisponible());
    }

    @Test
    void validarSinStock(){
        Producto producto = new Producto("Cuaderno", 5000, 0);

        assertFalse(producto.estaDisponible());
    }

    @Test
    void validarReduccionStock(){
        Producto producto = new Producto("Cuaderno", 5000, 10);

        producto.reducirStock(3);

        assertEquals(7, producto.getStock());
    }

    @Test
    void ExcepcionesVentaMayoraStock(){
        Producto producto = new Producto("Cuaderno", 5000, 5);

        assertThrows(IllegalArgumentException.class, () -> producto.reducirStock(10));
    }

    @Test
    void ExcepcionesPrecioNegativo() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Producto("Lapicero", -2000, 50);
        });
    }

    //en producto identifique que no tenemos un control de consistencia de stock al momento de hacer una insercion no se suma el precio por stock
    @Test
    void TotalValorStock(){
        Producto producto = new Producto("Cuaderno", 5000, 5);
        Carrito carrito = new Carrito();

        carrito.agregar(producto);

        assertEquals(5000, carrito.calcularTotal());
    }

}
