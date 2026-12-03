/*
 * EJERCICIO 4: El mayor de tres números
 * Pide al usuario tres números enteros: a, b y c (con Scanner).
 * Muestra cuál es el mayor.
 * Si el mayor se repite (empate entre el mayor y otro), muestra también: "Hay empate".
 * Si los tres son iguales, muestra: "Los tres números son iguales".
 *
 * Pista: usa if / else if / else. Puedes combinar condiciones con && y ||.
 */
import java.util.Scanner;

public class MayorDeTres {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Introduce el primer número:");
        int a = sc.nextInt();
        System.out.println("Introduce el segundo número:");
        int b = sc.nextInt();
        System.out.println("Introduce el tercer número:");
        int c = sc.nextInt();

        if (a == b && b == c){
            System.out.println("Los tres números son iguales");
        } else {
            int mayor = a;
            if (b > mayor){
                mayor = b;
            }
            if (c > mayor){
                mayor = c;
            }
            System.out.println("El mayor es: " + mayor);

            int veces = 0;
            if (a == mayor){
                veces++;
            }
            if (b == mayor){
                veces++;
            }
            if (c == mayor){
                veces++;
            }
            if (veces > 1){
                System.out.println("Hay empate");
            }
        }
        sc.close();
    }
}
