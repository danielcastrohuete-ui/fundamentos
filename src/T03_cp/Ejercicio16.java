package T03_cp;
/*
 * EJERCICIO 16: Contar dígitos de un número entero
 *
 * Pide un número entero (puede ser positivo, negativo o 0) y calcula cuántos
 * dígitos tiene usando divisiones sucesivas entre 10 (sin convertirlo a String).
 *
 * Ejemplo. Entrada: 4508
 * Salida esperada:
 *     Ejercicio 6
 *     El número 4508 tiene 4 dígitos
 *
 * Más pruebas:
 *   Entrada: 0 -> El número 0 tiene 1 dígitos
 *   Entrada: -72 -> El número -72 tiene 2 dígitos
 *   Entrada: 9 -> El número 9 tiene 1 dígitos
 *
 * Cómo se evalúa (sobre 10):
 *      2  Compila y lee el número sin usar String.length()
 *      3  Usa divisiones entre 10 en un bucle
 *      3  Funciona correctamente con el 0 (devuelve 1 dígito)
 *      2  Funciona con números negativos y conserva el número original para imprimirlo
 *
 * Criterios de evaluación de RA3 que trabaja: b, e, f
 */
import java.util.Scanner;

public class Ejercicio16 {
    public static void main(String[] args) {
        System.out.println("Ejercicio 6");
        Scanner sc = new Scanner(System.in);

        System.out.println("Introduce un número entero:");
        int numeroOriginal = sc.nextInt();

        // Trabajo con el valor absoluto para que el signo no cuente como dígito
        int numero = numeroOriginal < 0 ? -numeroOriginal : numeroOriginal;
        int digitos = 0;
        do {
            digitos++;
            numero = numero / 10;
        } while (numero > 0);

        // TODO: calcula el número de dígitos dividiendo entre 10 en un bucle
        // TODO: muestra "El número X tiene Y dígitos"
        System.out.println("El número " + numeroOriginal + " tiene " + digitos + " dígitos");

        sc.close();
    }
}
