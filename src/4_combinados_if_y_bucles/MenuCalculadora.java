import java.util.Scanner;

/*
 * EJERCICIO 12: Menú de calculadora
 * Crea una calculadora con este menú, que se repite hasta que el usuario elija salir:
 *   1. Sumar
 *   2. Restar
 *   3. Multiplicar
 *   4. Dividir
 *   5. Potencia (base elevada a exponente)
 *   0. Salir
 * Tras elegir una operación, pide los números necesarios y muestra el resultado.
 * Al salir, muestra cuántas operaciones (1 a 5) se han realizado con éxito.
 * Reglas:
 *   - Si la opción no es válida, muestra "Opción no válida".
 *   - No permitas dividir entre 0: muestra "No se puede dividir entre 0".
 */
public class MenuCalculadora {
    public static void main(String[] args) {
        // Escribe tu código aquí
        Scanner sc = new Scanner(System.in);
        int opcion;
        int operacionesExito = 0;
        do {
            System.out.println("1. Sumar");
            System.out.println("2. Restar");
            System.out.println("3. Multiplicar");
            System.out.println("4. Dividir");
            System.out.println("5. Potencia");
            System.out.println("0. Salir");
            System.out.print("Elige una opción: ");
            opcion = sc.nextInt();

            switch (opcion) {
                case 1:
                    System.out.print("Introduce primer número: ");
                    double s1 = sc.nextDouble();
                    System.out.print("Introduce segundo número: ");
                    double s2 = sc.nextDouble();
                    System.out.println("Resultado: " + (s1 + s2));
                    operacionesExito++;
                    break;
                case 2:
                    System.out.print("Introduce primer número: ");
                    double r1 = sc.nextDouble();
                    System.out.print("Introduce segundo número: ");
                    double r2 = sc.nextDouble();
                    System.out.println("Resultado: " + (r1 - r2));
                    operacionesExito++;
                    break;
                case 3:
                    System.out.print("Introduce primer número: ");
                    double m1 = sc.nextDouble();
                    System.out.print("Introduce segundo número: ");
                    double m2 = sc.nextDouble();
                    System.out.println("Resultado: " + (m1 * m2));
                    operacionesExito++;
                    break;
                case 4:
                    System.out.print("Introduce dividendo: ");
                    double d1 = sc.nextDouble();
                    System.out.print("Introduce divisor: ");
                    double d2 = sc.nextDouble();
                    if (d2 == 0){
                        System.out.println("No se puede dividir entre 0");
                    } else {
                        System.out.println("Resultado: " + (d1 / d2));
                        operacionesExito++;
                    }
                    break;
                case 5:
                    System.out.print("Introduce la base: ");
                    double base = sc.nextDouble();
                    System.out.print("Introduce el exponente (entero positivo): ");
                    int exponente = sc.nextInt();
                    double potencia = 1;
                    for (int i = 0; i < exponente; i++){
                        potencia *= base;
                    }
                    System.out.println("Resultado: " + potencia);
                    operacionesExito++;
                    break;
                case 0:
                    System.out.println("Operaciones realizadas con éxito: " + operacionesExito);
                    break;
                default:
                    System.out.println("Opción no válida");
            }
        } while (opcion != 0);
        sc.close();
    }
}
