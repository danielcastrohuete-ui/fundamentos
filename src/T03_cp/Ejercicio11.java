package T03_cp;/*
 * EJERCICIO 11: Cuenta atrás de despegue
 *
 * Pide un número entero positivo N y muestra una cuenta atrás desde N hasta 0,
 * terminando con el mensaje "¡Despegue!". Si el número introducido es negativo,
 * debe mostrar "Error: el número debe ser positivo" sin hacer la cuenta atrás.
 *
 * Ejemplo. Entrada: 5
 * Salida esperada:
 *     Ejercicio 1
 *     5
 *     4
 *     3
 *     2
 *     1
 *     0
 *     ¡Despegue!
 *
 * Más pruebas:
 *   Entrada: 0
 *       0
 *       ¡Despegue!
 *   Entrada: -3
 *       Error: el número debe ser positivo
 *
 * Cómo se evalúa (sobre 10):
 *      2  Compila y lee el dato
 *      2  Valida que el número no sea negativo
 *      4  El bucle cuenta correctamente de N a 0 inclusive
 *      2  Formato de salida exacto
 *
 * Criterios de evaluación de RA3 que trabaja: a, b, e
 */
import java.util.Scanner;

public class Ejercicio11 {
    public static void main(String[] args) {
        System.out.println("Ejercicio 11");
        Scanner sc = new Scanner(System.in);

        System.out.println("Introduce el inicio de la cuenta atrás:");
        int inicio = sc.nextInt();

        if (inicio < 0){
            System.out.println("Error: el número debe ser positivo");
        } else {
            for (int i = inicio; i >= 0; i--){
                System.out.println(i);
            }
            System.out.println("¡Despegue!");
        }

        sc.close();
    }
}
