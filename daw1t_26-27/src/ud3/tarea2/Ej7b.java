package ud3.tarea2;

import java.util.Scanner;

public class Ej7b {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Jugador 1, introduce la contraseña: ");
        String contrasena = sc.nextLine();

        System.out.println("\nPistas:");
        System.out.println("Número de caracteres: " + contrasena.length());
        System.out.println("Primera letra: " + contrasena.charAt(0));
        System.out.println("Última letra: " + contrasena.charAt(contrasena.length() - 1));

        boolean acertado = false;
        String intento;

        while (!acertado) {
            System.out.print("\nJugador 2, introduce una palabra: ");
            intento = sc.nextLine();

            if (intento.equals(contrasena)) {
                System.out.println("Acertaste");
                acertado = true;
            } else if (intento.compareTo(contrasena) < 0) {
            	System.out.println("La palabra introducida es menor que la contraseña");
            } else {
            	System.out.println("La palabra introducida es mayor que la contraseña");
            }
        }

        sc.close();
    }
}
