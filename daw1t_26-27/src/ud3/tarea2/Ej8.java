package ud3.tarea2;

import java.util.Scanner;

public class Ej8 {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        System.out.print("Introduce una frase: ");
        String frase = teclado.nextLine();

        String mensaje;

        if (frase.startsWith("Javalín, javalón")) {

            mensaje = frase.substring("Javalín, javalón".length()).trim();

            System.out.println("Idioma de Javalandia");
            System.out.println("Mensaje: " + mensaje);

        } else if (frase.endsWith("javalén, len, len")) {

            mensaje = frase.substring(
                    0,
                    frase.length() - "javalén, len, len".length()
            ).trim();

            System.out.println("Idioma de Javalandia");
            System.out.println("Mensaje: " + mensaje);

        } else {

            System.out.println("No pertenece al idioma de Javalandia");

        }

        teclado.close();
    }
}