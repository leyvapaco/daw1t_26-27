package ud3.ordenacion;

public class OrdenacionInsercion {

    // Método que implementa el algoritmo de inserción
	// Es como extraer una a una, una carta de un mazo de cartas, y conforme 
	// la vamos extrayendo, la colocamos en la mano en su orden correcto
	
    public static void insertionSort(int[] arr) {
        int n = arr.length;
        for (int i = 1; i < n; i++) {
            int key = arr[i];       // key: Elemento que vamos a insertar
            int j = i - 1;

            // Desplazar elementos mayores que 'key' una posición a la derecha
            while (j >= 0 && arr[j] > key) {
                arr[j + 1] = arr[j];
                j = j - 1;
            }
            // Insertar 'key' en la posición correcta
            arr[j + 1] = key;
        }
    }
    // Método auxiliar para imprimir el array
    public static void printArray(int[] arr) {
        for (int num : arr) {
            System.out.print(num + " ");
        }
        System.out.println();
    }

    // Programa principal
    public static void main(String[] args) {
        int[] arr = {7, 3, 5, 2, 6};

        System.out.println("Array original:");
        printArray(arr);

        insertionSort(arr);

        System.out.println("Array ordenado:");
        printArray(arr);
    }
}
