/*
 * EJERCICIO 03: Múltiplos y última cifra
 *
 * Lee un número entero positivo y muestra: si es par, si es múltiplo de 3,
 * si es múltiplo de 5, si es múltiplo de 15, su última cifra y el número
 * sin su última cifra.
 *
 * Todo se hace con % y /. Para el múltiplo de 15 no repitas cuentas: ya
 * tienes calculados los otros dos booleanos.
 *
 * Ejemplo. Entrada: 135
 * Salida esperada:
 *     Ejercicio 17
 *     Es par: false
 *     Multiplo de 3: true
 *     Multiplo de 5: true
 *     Multiplo de 15: true
 *     Ultima cifra: 5
 *     Sin la ultima cifra: 13
 *
 * Más pruebas (no repito la línea "Ejercicio 17"):
 *   Entrada: 48
 *       Es par: true
 *       Multiplo de 3: true
 *       Multiplo de 5: false
 *       Multiplo de 15: false
 *       Ultima cifra: 8
 *       Sin la ultima cifra: 4
 *   Entrada: 0 (El cero)
 *       Es par: true
 *       Multiplo de 3: true
 *       Multiplo de 5: true
 *       Multiplo de 15: true
 *       Ultima cifra: 0
 *       Sin la ultima cifra: 0
 *   Entrada: 7 (Una sola cifra)
 *       Es par: false
 *       Multiplo de 3: false
 *       Multiplo de 5: false
 *       Multiplo de 15: false
 *       Ultima cifra: 7
 *       Sin la ultima cifra: 0
 *   Entrada: 100
 *       Es par: true
 *       Multiplo de 3: false
 *       Multiplo de 5: true
 *       Multiplo de 15: false
 *       Ultima cifra: 0
 *       Sin la ultima cifra: 10
 *
 * Cómo se evalúa (sobre 10):
 *      2  Compila y lee el entero
 *      3  Par, múltiplo de 3 y múltiplo de 5 correctos
 *      1  El múltiplo de 15 reutiliza los otros dos con &&
 *      2  Última cifra y número sin la última cifra
 *      1  Funciona con 0 y con una sola cifra
 *      1  Comentarios en el código
 *
 * Criterios de evaluación de RA1 que trabaja: g
 */
import java.util.Scanner;

public class Ejercicio03 {
    public static void main(String[] args) {
        System.out.println("Ejercicio 03");
        Scanner sc = new Scanner(System.in);
        System.out.print("Introduce un número entero positivo: ");
        int numero = sc.nextInt();

        boolean esPar = numero % 2 == 0;
        boolean esMultiploDe3 = numero % 3 == 0;
        boolean esMultiploDe5 = numero % 5 == 0;
        boolean esMultiploDe15 = esMultiploDe3 && esMultiploDe5;
        int ultimaCifra = numero % 10;
        int sinUltimaCifra = numero / 10;

        System.out.println("Es par: " + esPar);
        System.out.println("Multiplo de 3: " + esMultiploDe3);
        System.out.println("Multiplo de 5: " + esMultiploDe5);
        System.out.println("Multiplo de 15: " + esMultiploDe15);
        System.out.println("Ultima cifra: " + ultimaCifra);
        System.out.println("Sin la ultima cifra: " + sinUltimaCifra);

        // TODO: lee el numero, calcula los cuatro booleanos, la ultima cifra y el numero sin la ultima cifra
        sc.close();
    }
}
