/*
 * EJERCICIO 8: De grados Celsius a Fahrenheit y Kelvin
 *
 * Pide una temperatura en grados Celsius (con decimales) y muéstrala
 * convertida a Fahrenheit y a Kelvin.
 *
 * F = C * 9 / 5 + 32        K = C + 273.15
 *
 * El 273.15 va en una constante. Cuidado con la fracción 9 / 5: si los dos
 * son enteros, Java la calcula como 1.
 *
 * Ejemplo. Entrada: 100
 * Salida esperada:
 *     Ejercicio 8
 *     Celsius: 100.0
 *     Fahrenheit: 212.0
 *     Kelvin: 373.15
 *
 * Más pruebas (no repito la línea "Ejercicio 8"):
 *   Entrada: 0
 *       Celsius: 0.0
 *       Fahrenheit: 32.0
 *       Kelvin: 273.15
 *   Entrada: -40
 *       Celsius: -40.0
 *       Fahrenheit: -40.0
 *       Kelvin: 233.14999999999998
 *
 * Nota: Según cómo escribas la fórmula, el último decimal puede cambiar
 *       (98.6 o 98.60000000000001). Si todo lo demás coincide, está bien.
 *
 * Cómo se evalúa (sobre 10):
 *      2  Compila y lee un double
 *      3  Fahrenheit correcto (sin el fallo de 9 / 5 con enteros)
 *      2  Kelvin correcto
 *      1  273.15 como constante final con nombre en mayúsculas
 *      1  La salida coincide con los ejemplos
 *      1  Comentarios en el código
 *
 * Criterios de evaluación de RA1 que trabaja: d, f, g
 */

public class Ejercicio08 {
    public static void main(String[] args) {
        System.out.println("Ejercicio 8");

    }
}
