package com.generation;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class CarritoTest {

    @Test
    void carritoVacio() {
        Carrito carrito = new Carrito();

        assertTrue(carrito.estaVacio());
    }

    @Test
    void AñadirAlCarrito(){
        Carrito carrito = new Carrito();
        Producto producto = new Producto("Lapicero", 2000, 10);

        carrito.agregar(producto);

        assertEquals(1, carrito.cantidadDeProductos());
    }

    @Test
    void sumaProductosEnCarrito(){
        Carrito carrito = new Carrito();
        Producto p1 = new Producto("Lapicero", 2000.0, 10);
        Producto p2 = new Producto("Borrador", 500.0, 10);

        carrito.agregar(p1);
        carrito.agregar(p2);

        assertEquals(2500, carrito.calcularTotal());
    }

    @Test
    void contenidoCarrito(){
        Carrito carrito = new Carrito();
        Producto producto = new Producto("Lapicero", 2000.0, 10);

        carrito.agregar(producto);

        assertFalse(carrito.estaVacio());
    }

    @Test
    void CarritoVacioTotalCero(){
        Carrito carrito = new Carrito();

        double total = carrito.calcularTotal();

        assertEquals(0, total);
    }






}
