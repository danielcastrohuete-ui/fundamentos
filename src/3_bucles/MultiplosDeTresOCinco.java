/*
 * EJERCICIO 9: Múltiplos de 3 o de 5
 * Calcula la suma de todos los números naturales menores que 1000 que sean
 * múltiplos de 3 o de 5. Muestra:
 *   - Cuántos números cumplen la condición.
 *   - La suma de todos ellos.
 *   - La media de esos números con dos decimales.
 * Un número no debe contarse dos veces si es múltiplo de 3 y de 5 a la vez.
 */
public class MultiplosDeTresOCinco {
    public static void main(String[] args) {
        // Escribe tu código aquí
        int multiplos = 0;
        int contador = 0;
        for (int i = 1; i <= 1000; i++){
            if (i % 3 == 0 || i % 5 == 0){
                multiplos += i;
                contador++;
            }

        }
        double media = (double) multiplos / contador;
        System.out.println(contador + " números cumplen la condición");
        System.out.println("La suma de todos ellos es: " + multiplos);
        System.out.printf("La media de esos números es : %.2f  %n" , media);
    }
}
