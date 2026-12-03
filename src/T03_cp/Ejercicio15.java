package T03_cp;
/*
 * EJERCICIO 15: Lectura de temperaturas hasta centinela
 *
 * Lee temperaturas enteras por teclado hasta que el usuario introduzca -999
 * (valor centinela que NO debe incluirse en los cálculos). Muestra cuántas
 * temperaturas válidas se introdujeron, la temperatura máxima y la mínima.
 * Si el primer número es -999, muestra "No se han introducido datos".
 *
 * Ejemplo. Entradas: 15, 22, -3, 18, -999
 * Salida esperada:
 *     Ejercicio 5
 *     Total: 4 | Máxima: 22 | Mínima: -3
 *
 * Más pruebas:
 *   Entradas: -999 -> No se han introducido datos
 *   Entradas: -10, -5, -20, -999 -> Total: 3 | Máxima: -5 | Mínima: -20
 *
 * Cómo se evalúa (sobre 10):
 *      2  Compila y detiene la lectura exactamente al leer -999
 *      2  No incluye -999 en el conteo ni en el mínimo
 *      3  Calcula correctamente máximo y mínimo (incluso si todos son negativos)
 *      2  Gestiona el caso de 0 datos introducidos
 *      1  Formato de salida exacto
 *
 * Criterios de evaluación de RA3 que trabaja: a, b, e, f
 */
import java.util.Scanner;

public class Ejercicio15 {
    public static void main(String[] args) {
        System.out.println("Ejercicio 15");
        final int CENTINELA = -999;
        int temp;
        int total = 0;
        int maxima = 0;
        int minima = 0;
        Scanner sc = new Scanner(System.in);

        System.out.print("Introduce temperaturas (-999 para terminar):");
        temp = sc.nextInt();
        // TODO: implementa la lectura con centinela y calcula total, máxima y mínima
        while (temp != CENTINELA){
            if (total == 0){
                maxima = temp;
                minima = temp;
            }
            total++;
            if (temp > maxima){
                maxima = temp;
            }
            if (temp < minima){
                minima = temp;
            }
            temp = sc.nextInt();
        }
        if (total == 0){
            System.out.println("No se han introducido datos");
        }else{
            System.out.println("Total: " + total + " | Máxima: " + maxima + " | Mínima: " + minima);
        }

        sc.close();
    }
}
