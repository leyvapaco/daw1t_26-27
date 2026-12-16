package ud3.ordenacion;
import java.util.Arrays;

/*
 * Árbol de llamadas exacto para: {10, 7, 3, 9, 1, 5}
 * (Pivote = array[fin] | Condición de entrada: inicio < fin)
 *
 *                       quicksort(0, 5)
 *                    [10, 7, 3, 9, 1, (5)]
 *                             |
 *              particion(0, 5) -> pivote 5 en índice 2
 *                   [3, 1, (5), 9, 7, 10]
 *                     /               \
 *                    /                 \
 *         quicksort(0, 1)            quicksort(3, 5)  (pasamos las posiciones de inicio y fin)
 *            [3, (1)]                  [9, 7, (10)]
 *               |                           |
 *   particion(0, 1) -> piv. 1 en idx 0   particion(3, 5) -> piv. 10 en idx 5
 *            [(1), 3]                  [9, 7, (10)]
 *             /     \                    /        \
 *   qs(0, -1)       qs(1, 1)       qs(3, 4)       qs(6, 5)
 *   (inicio>=fin)   (inicio>=fin)   [9, (7)]      (inicio>=fin)
 *    No entra        No entra          |           No entra
 *                            particion(3, 4) -> piv. 7 en idx 3
 *                                   [(7), 9]
 *                                    /    \
 *                            qs(3, 2)      qs(4, 4)
 *                            (inicio>=fin) (inicio>=fin)
 *                             No entra      No entra
 *
 * Estado final en memoria: [1, 3, 5, 7, 9, 10]
 */

public class OrdenacionQuickSort {

    // Método principal de Quicksort
    public static void quicksort(int[] array, int inicio, int fin) {
        if (inicio < fin) {
            int indicePivote = particion(array, inicio, fin);

            // Ordenar recursivamente las dos mitades
            quicksort(array, inicio, indicePivote - 1);
            quicksort(array, indicePivote + 1, fin);
        }
    }

    // Coloca el pivote en su lugar correcto
    
    private static int particion(int[] array, int inicio, int fin) {
        int pivote = array[fin]; // Elegimos el último elemento como pivote
        int i = inicio - 1;      // Índice de la frontera de los menores

        for (int j = inicio; j < fin; j++) {
            if (array[j] <= pivote) {
                i++;
                intercambiar(array, i, j);
            }
        }

        // Colocamos el pivote en su posición final
        intercambiar(array, i + 1, fin);

        return i + 1;
    }

    // Método auxiliar para evitar repetir las 3 líneas de intercambio
    private static void intercambiar(int[] array, int a, int b) {
        int temp = array[a];
        array[a] = array[b];
        array[b] = temp;
    }

    // Método main para probar el algoritmo
    public static void main(String[] args) {
        int[] numeros = {10, 7, 3, 9, 1, 5};

        System.out.println("Array original: " + Arrays.toString(numeros));

        quicksort(numeros, 0, numeros.length - 1);

        System.out.println("Array ordenado: " + Arrays.toString(numeros));
    }
}