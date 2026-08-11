package com.huaripaucar.testing;

public class ReporteCalificacion {

    public static void main(String[] args) {
        Calificacion calificacion = new Calificacion();

        System.out.println("=== Probar calcularPromedio() ===");
        imprimirPromedio(calificacion, 15, 14, 16, 15);
        imprimirPromedio(calificacion, 10, 12, 14, 12);
        imprimirPromedio(calificacion, 20, 18, 16, 18);

        System.out.println();
        System.out.println("=== Probar estaAprobado() ===");
        imprimirAprobado(calificacion, 15, true);
        imprimirAprobado(calificacion, 13, true);
        imprimirAprobado(calificacion, 12, false);
        imprimirAprobado(calificacion, 5, false);
        imprimirAprobado(calificacion, 12.99, false);
    }

    private static void imprimirPromedio(Calificacion calificacion, double n1, double n2, double n3, double esperado) {
        double resultado = calificacion.calcularPromedio(n1, n2, n3);
        String estado = (resultado == esperado) ? "OK" : "FALLO";
        System.out.printf("Casos: %.0f, %.0f, %.0f -> Esperado: %.0f -> Obtenido: %.0f [%s]%n",
                n1, n2, n3, esperado, resultado, estado);
    }

    private static void imprimirAprobado(Calificacion calificacion, double promedio, boolean esperado) {
        boolean resultado = calificacion.estaAprobado(promedio);
        String estado = (resultado == esperado) ? "OK" : "FALLO";
        System.out.printf("Promedio: %.2f -> Esperado: %s -> Obtenido: %s [%s]%n",
                promedio, esperado, resultado, estado);
    }
}
