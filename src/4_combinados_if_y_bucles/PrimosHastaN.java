import java.util.Scanner;

/*
 * EJERCICIO 11: Números primos hasta N
 * Pide al usuario un entero N mayor que 1 con Scanner.
 * Muestra todos los números primos desde 2 hasta N, separados por espacios,
 * y al final cuántos primos hay en total.
 * Un número es primo si solo es divisible entre 1 y entre sí mismo.
 * Ejemplo: si N = 20, muestra: 2 3 5 7 11 13 17 19 y "Total: 8 primos".
 * Pista: para cada número, comprueba con un bucle si algún divisor entre 2 y n-1 lo divide.
 */
public class PrimosHastaN {
    public static void main(String[] args) {
        // Escribe tu código aquí
        Scanner sc = new Scanner(System.in);
        System.out.print("Introduce N (mayor que 1): ");
        int n = sc.nextInt();
        int total = 0;
        for (int candidato = 2; candidato <= n; candidato++){
            boolean esPrimo = true;
            for (int divisor = 2; divisor < candidato; divisor++){
                if (candidato % divisor == 0){
                    esPrimo = false;
                }
            }
            if (esPrimo){
                System.out.print(candidato + " ");
                total++;
            }
        }
        System.out.println();
        System.out.println("Total: " + total + " primos");
        sc.close();
    }
}
