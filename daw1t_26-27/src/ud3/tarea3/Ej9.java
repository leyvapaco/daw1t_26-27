package ud3.tarea3;

public class Ej9 {

    // Función que devuelve el número de aciertos
	    static int contarAciertos(int[] apuesta, int[] ganadora) {
        int aciertos = 0;
        int i = 0;

        // Comprobamos para cada apuesta si está en el array ganadora.
        while (i < apuesta.length) {
            int j = 0;
            boolean encontrado = false;

            // Buscamos el número mientras queden elementos y no lo hayamos encontrado
            while (j < ganadora.length && !encontrado) {
                if (apuesta[i] == ganadora[j]) {
                    aciertos++;
                    encontrado = true; // Esta condición detiene el bucle en la siguiente comprobación
                }
                j++;
            }
            i++;
        }

        return aciertos;
    }

    // Programa principal para probar la función
    public static void main(String[] args) {
        // Ejemplo de apuesta y combinación ganadora
        int[] apuesta = {3, 15, 22, 28, 35, 42};
        int[] ganadora = {7, 15, 22, 30, 35, 40};

        // Llamamos a la función
        int resultado = contarAciertos(apuesta, ganadora);

        // Mostramos el resultado
        System.out.println("Número de aciertos: " + resultado);
    }
}