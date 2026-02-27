package org.example;

public class Main {

    // Ejercicio 1
    public static int calcularPrecioFinal(int precioBase, int descuento) {
        return precioBase - (precioBase * descuento / 100);
    }

    // Ejercicio 3
    public static int calcularPrecioFinalSeguro(int precioBase, int descuento) {
        if (precioBase < 0) precioBase = 0;
        if (descuento < 0) descuento = 0;
        if (descuento > 100) descuento = 100;

        return precioBase - (precioBase * descuento / 100);
    }

    // Ejercicio 5
    public static int maximo(int[] datos) {
        if (datos == null || datos.length == 0) {
            throw new IllegalArgumentException("Array vacío");
        }

        int max = datos[0];
        for (int i = 1; i < datos.length; i++) {
            if (datos[i] > max) {
                max = datos[i];
            }
        }
        return max;
    }

    // Ejercicio 8
    public static String clasificarEdad(int edad) {
        if (edad < 0) {
            return "ERROR";
        } else if (edad < 12) {
            return "NIÑO";
        } else if (edad < 18) {
            return "ADOLESCENTE";
        } else {
            return "ADULTO";
        }
    }


    public static void main(String[] args) {

        System.out.println("=== calcularPrecioFinal ===");
        System.out.println(calcularPrecioFinal(100, 10)); // 90
        System.out.println(calcularPrecioFinal(100, -10)); // 110 (caso raro)

        System.out.println("\n=== calcularPrecioFinalSeguro ===");
        System.out.println(calcularPrecioFinalSeguro(100, 150)); // 0
        System.out.println(calcularPrecioFinalSeguro(-50, 20)); // 0

        System.out.println("\n=== maximo ===");
        int[] datos = {5, 9, 2, 15, 3};
        System.out.println(maximo(datos)); // 15

        System.out.println("\n=== clasificarEdad ===");
        System.out.println(clasificarEdad(-1)); // ERROR
        System.out.println(clasificarEdad(5));  // NIÑO
        System.out.println(clasificarEdad(15)); // ADOLESCENTE
        System.out.println(clasificarEdad(30)); // ADULTO
    }
}