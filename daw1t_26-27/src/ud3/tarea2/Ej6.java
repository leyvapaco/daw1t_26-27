package ud3.tarea2;

import java.util.Scanner;

public class Ej6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Jugador 1, introduce la contraseña: ");
        String contrasena = sc.nextLine();

        System.out.println("\nPistas:");
        System.out.println("Número de caracteres: " + contrasena.length());
        System.out.println("Primera letra: " + contrasena.charAt(0));
        System.out.println("Última letra: " + contrasena.charAt(contrasena.length() - 1));

        System.out.print("\nJugador 2, intenta acertarla: ");
        String intento = sc.nextLine();

        if (contrasena.equals(intento)) {
            System.out.println("Acertaste");
        } else {
            System.out.println("Fallaste");
        }

        sc.close();
    }
}