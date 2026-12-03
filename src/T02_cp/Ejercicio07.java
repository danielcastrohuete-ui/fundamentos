/*
 * EJERCICIO 7: Media de tres notas
 *
 * Lee tres notas (pueden tener decimales) y muestra la suma y la media. Ya
 * tienes preparada la lectura de la primera y la línea que configura el
 * Scanner; haz tú las otras dos.
 *
 * Cuidado con la media: nota1 + nota2 + nota3 / 3 no hace lo que parece.
 * Deja en un comentario por qué.
 *
 * Ejemplo. Entrada: 6.5 7 8.25
 * Salida esperada:
 *     Ejercicio 7
 *     Suma: 21.75
 *     Media: 7.25
 *
 * Más pruebas (no repito la línea "Ejercicio 7"):
 *   Entrada: 5 5 5
 *       Suma: 15.0
 *       Media: 5.0
 *   Entrada: 0 10 5
 *       Suma: 15.0
 *       Media: 5.0
 *   Entrada: 7 8 8
 *       Suma: 23.0
 *       Media: 7.666666666666667
 *
 * Nota: Si el programa te pide decimales con coma y tú escribes punto (o al
 *       revés), se para con error. Aquí se escribe con punto.
 *
 * Nota: Que salgan muchos decimales (7.666666666666667) es normal.
 *
 * Cómo se evalúa (sobre 10):
 *      2  Compila y lee las tres notas como double
 *      2  La suma es correcta
 *      2  La media es correcta (paréntesis o variable intermedia)
 *      2  La salida coincide con los ejemplos
 *      1  Explica en un comentario por qué nota1 + nota2 + nota3 / 3 está
 *         mal
 *      1  Nombres de variables claros y comentarios
 *
 * Criterios de evaluación de RA1 que trabaja: d, g
 */
import java.util.Scanner;

public class Ejercicio07 {
    public static void main(String[] args) {
        System.out.println("Ejercicio 7");

        Scanner sc = new Scanner(System.in);
        double nota1 = sc.nextDouble();
        double nota2 = sc.nextDouble();
        double nota3 = sc.nextDouble();

        double suma = nota1 + nota2 + nota3;
        // nota1 + nota2 + nota3 / 3 está mal porque la división "/ 3" solo se
        // aplica a nota3 (tiene más prioridad que la suma). Hay que sumar
        // primero y dividir después, con paréntesis.
        double media = (nota1 + nota2 + nota3) / 3;

        System.out.println("Suma: " + suma);
        System.out.println("Media: " + media);

        sc.close();
    }
}
