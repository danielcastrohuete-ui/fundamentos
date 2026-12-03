/*
 * EJERCICIO 1: Variables y tipos de datos
 *
 * Declara una variable para cada uno de estos datos, eligiendo el tipo que
 * mejor encaja: nombre, edad, altura , inicial del apellido, si es mayor de edad
 * y habitantes del planeta (unos 8.100 millones, que no caben en un int).
 *
 * Después muéstralos todos, uno por línea y con el formato de la salida de
 * ejemplo. Puedes usar tus datos; el ejemplo lleva unos inventados.
 *
 * Salida de ejemplo (con datos inventados; pon los tuyos):
 *     Ejercicio 1
 *     Nombre: Laura
 *     Edad: 19
 *     Altura: 1.68
 *     Inicial del apellido: S
 *     Mayor de edad: true
 *     Habitantes del planeta: 8100000000
 *
 * Nota: Cada tipo tiene su forma de escribir el valor: el texto va entre
 *       comillas dobles, el char entre comillas simples y los long grandes
 *       acaban en L. Quítale la L al número grande, mira el error que da el
 *       compilador y apúntalo en un comentario.
 *
 * Nota: Nombres de variable en camelCase: esMayorDeEdad, no
 *       es_mayor_de_edad ni EsMayorDeEdad.
 *
 * Cómo se evalúa (sobre 10):
 *      2  Compila y se ejecuta
 *      3  Tipo adecuado en cada variable (0,5 por variable)
 *      2  La salida sale una variable por línea con el formato pedido
 *      1  Los literales están bien escritos (comillas, comillas simples, L)
 *      1  Nombres en camelCase
 *      1  Comenta el error del compilador al quitar la L
 *
 * Criterios de evaluación de RA1 que trabaja: d, e, f
 */
public class Ejercicio01 {
    public static void main(String[] args) {
        System.out.println("Ejercicio 1");
        // Datos de una persona
        String nombre = "Laura";
        int edad = 19;
        double altura = 1.68;
        char inicial = 'L';
        boolean esMayorDeEdad = edad >= 18;
        // Sin la L, el compilador da error: "integer number too large"
        // porque 8100000000 no cabe en un int (límite 2147483647).
        long habitantes = 8100000000L;

        System.out.println("Nombre: " + nombre);
        System.out.println("Edad: " + edad);
        System.out.println("Altura: " + altura);
        System.out.println("Inicial del apellido: " + inicial);
        System.out.println("Mayor de edad: " + esMayorDeEdad);
        System.out.println("Habitantes del planeta: " + habitantes);
    }
}
