package T03_cp;/*
 * EJERCICIO 17: Comprobador de número primo
 *
 * Pide un número entero N y determina si es primo o no. Recuerda que un número
 * primo es un entero mayor que 1 que solo tiene dos divisores positivos: 1 y él mismo.
 * Cualquier número menor o igual a 1 NO es primo.
 *
 * Ejemplo. Entrada: 17
 * Salida esperada:
 *     Ejercicio 17
 *     17 es primo
 *
 * Más pruebas:
 *   Entrada: 1 -> 1 no es primo
 *   Entrada: 0 -> 0 no es primo
 *   Entrada: -5 -> -5 no es primo
 *   Entrada: 2 -> 2 es primo
 *   Entrada: 25 -> 25 no es primo
 *
 * Cómo se evalúa (sobre 10):
 *      2  Compila y lee el dato
 *      2  Descarta correctamente números <= 1
 *      4  Comprueba divisores mediante bucle y variable booleana (SIN USAR BREAK!!)
 *      2  Funciona con el caso límite 2
 *
 * Criterios de evaluación de RA3 que trabaja: a, b, e, f
 */
import java.util.Scanner;

public class Ejercicio17 {
    public static void main(String[] args) {
        System.out.println("Ejercicio 17");
        Scanner sc = new Scanner(System.in);

        System.out.println("Introduce un número:");
        int n = sc.nextInt();

        boolean esPrimo = n > 1;
        for (int divisor = 2; divisor < n; divisor++){
            if (n % divisor == 0){
                esPrimo = false;
            }
        }

        // TODO: usa una variable boolean esPrimo para determinar si n es primo
        // TODO: muestra "N es primo" o "N no es primo"
        if (esPrimo){
            System.out.println(n + " es primo");
        } else {
            System.out.println(n + " no es primo");
        }

        sc.close();
    }
}
