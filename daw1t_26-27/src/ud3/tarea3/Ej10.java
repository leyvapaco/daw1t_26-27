package ud3.tarea3;

import java.util.Scanner;
import java.util.Arrays;

public class Ej10 {

    // Función que rellena la tabla con números pares y devuelve los impares desechados
    static int rellenaPares(int[] numeros) {
        Scanner sc = new Scanner(System.in);
        int imparesDesechados = 0;
        int i = 0;

        // Continuamos pidiendo números hasta llenar toda la tabla
        while (i < numeros.length) {
            System.out.print("Introduce un número entero (" + (i + 1) + "/" + numeros.length + "): ");
            int num = sc.nextInt();

            if (num % 2 == 0) {
                numeros[i] = num;
                i++; // Solo avanzamos de posición cuando guardamos un par
            } else {
                imparesDesechados++;
            }
        }

        return imparesDesechados;
    }

    // Programa principal para probar la función
    public static void main(String[] args) {
        int[] tablaPares = new int[5]; // Tamaño de prueba, por ejemplo 5 elementos

        System.out.println("Rellena la tabla con " + tablaPares.length + " números pares:");
        int desechados = rellenaPares(tablaPares);

        System.out.println("\nTabla resultante: " + Arrays.toString(tablaPares));
        System.out.println("Cantidad de números impares desechados: " + desechados);
    }
}