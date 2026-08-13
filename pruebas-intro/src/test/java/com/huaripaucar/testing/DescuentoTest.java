package com.huaripaucar.testing;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class DescuentoTest {

    private final Descuento descuento = new Descuento();

    // ---------- Casos sugeridos ----------

    @Test
    void debeCalcularPrecioFinalConDescuentoDiez() {
        // Arrange
        double precio = 100;
        double porcentajeDescuento = 10;

        // Act
        double resultado = descuento.calcularPrecioFinal(precio, porcentajeDescuento);

        // Assert
        assertEquals(90, resultado);
    }

    @Test
    void debeCalcularPrecioFinalConDescuentoVeinte() {
        // Arrange
        double precio = 200;
        double porcentajeDescuento = 20;

        // Act
        double resultado = descuento.calcularPrecioFinal(precio, porcentajeDescuento);

        // Assert
        assertEquals(160, resultado);
    }

    @Test
    void debeCalcularPrecioFinalSinDescuento() {
        // Arrange
        double precio = 50;
        double porcentajeDescuento = 0;

        // Act
        double resultado = descuento.calcularPrecioFinal(precio, porcentajeDescuento);

        // Assert
        assertEquals(50, resultado);
    }

    @Test
    void debeCalcularPrecioFinalConDescuentoCincuenta() {
        // Arrange
        double precio = 500;
        double porcentajeDescuento = 50;

        // Act
        double resultado = descuento.calcularPrecioFinal(precio, porcentajeDescuento);

        // Assert
        assertEquals(250, resultado);
    }

    // ---------- Requisito adicional: caso propio ----------

    /*
     * Caso elegido: precio = 300, descuento = 100%.
     * Decidí probarlo porque es un caso límite (borde): representa un descuento
     * total, donde el producto pasaría a costar 0. Es importante verificar que
     * el método no falle ni devuelva un valor negativo o inesperado cuando el
     * descuento alcanza su máximo posible (100%).
     */
    @Test
    void debeCalcularPrecioFinalConDescuentoTotal() {
        // Arrange
        double precio = 300;
        double porcentajeDescuento = 100;

        // Act
        double resultado = descuento.calcularPrecioFinal(precio, porcentajeDescuento);

        // Assert
        assertEquals(0, resultado);
    }
}
