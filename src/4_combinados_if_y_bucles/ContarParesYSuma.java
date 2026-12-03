import java.util.Scanner;

/*
 * EJERCICIO 10: Contar y sumar números pares
 * Pide al usuario un límite N (entero positivo) con Scanner.
 * Recorre los números del 1 al N y calcula:
 *   - Cuántos son pares.
 *   - La suma de todos los pares.
 * Muestra al final:
 *   Hay X números pares entre 1 y N, y su suma es Y.
 * Si N no es positivo, muestra "El número debe ser positivo" y termina.
 */
public class ContarParesYSuma {
    public static void main(String[] args) {
        // Escribe tu código aquí
        Scanner sc = new Scanner(System.in);
        int n;
        int pares = 0;
        int sumaPares = 0;
        do {
            System.out.print("Introducir límite: ");
            n = sc.nextInt();
            if (n <= 0){
                System.out.println("El número debe ser positivo");
            }
        }while(n <= 0);

        for (int i = 1; i <= n; i++){
            if (i % 2 == 0){
                pares++;
                sumaPares += i;
            }
        }
        System.out.println("Hay " + pares + " números pares entre 1 y " + n + ", y su suma es " + sumaPares + ".");
        sc.close();
    }
}
