package com.huaripaucar.testing;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class CalificacionTest {

    private final Calificacion calificacion = new Calificacion();

    // ---------- Pruebas de calcularPromedio() ----------

    @Test
    void debeCalcularPromedioCasoUno() {
        double resultado = calificacion.calcularPromedio(15, 14, 16);
        assertEquals(15, resultado);
    }

    @Test
    void debeCalcularPromedioCasoDos() {
        double resultado = calificacion.calcularPromedio(10, 12, 14);
        assertEquals(12, resultado);
    }

    @Test
    void debeCalcularPromedioCasoTres() {
        double resultado = calificacion.calcularPromedio(20, 18, 16);
        assertEquals(18, resultado);
    }

    // ---------- Pruebas de estaAprobado() ----------

    @Test
    void debeEstarAprobadoConPromedioQuince() {
        assertTrue(calificacion.estaAprobado(15));
    }

    @Test
    void debeEstarAprobadoConPromedioTreceLimite() {
        assertTrue(calificacion.estaAprobado(13));
    }

    @Test
    void noDebeEstarAprobadoConPromedioDoce() {
        assertFalse(calificacion.estaAprobado(12));
    }

    @Test
    void noDebeEstarAprobadoConPromedioCinco() {
        assertFalse(calificacion.estaAprobado(5));
    }

    @Test
    void noDebeEstarAprobadoConPromedioJustoDebajoDelLimite() {
        assertFalse(calificacion.estaAprobado(12.99));
    }
}
