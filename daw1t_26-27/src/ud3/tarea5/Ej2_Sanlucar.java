package ud3.tarea5;
import java.util.Random;
import java.util.Scanner;

public class Ej2_Sanlucar {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);
        Random random = new Random();

        String[] caballos = {
                "Rayo",
                "Pegaso",
                "Trueno",
                "Relampago",
                "Tornado"
        };

        int[] posiciones = new int[caballos.length];
        double[] apuestas = new double[caballos.length];

        double totalApostado = realizarApuestas(teclado, caballos, apuestas);

        System.out.println("\n===== APUESTAS REALIZADAS =====");

        for (int i = 0; i < caballos.length; i++) {
            System.out.println(caballos[i] + ": " + apuestas[i] + " €");
        }

        boolean carreraTerminada = false;
        int ronda = 0;

        while (!carreraTerminada) {

            ronda++;

            System.out.println("\nPulse ENTER para disputar la ronda " + ronda);
            teclado.nextLine();

            System.out.println("\nRonda " + ronda);

            for (int i = 0; i < caballos.length; i++) {

                int avance = random.nextInt(3) + 1;
                posiciones[i] += avance;

                System.out.printf("%-11s: ", caballos[i]);

                for (int j = 0; j < posiciones[i]; j++) {
                    System.out.print("#");
                }

                System.out.println();

                if (posiciones[i] >= 20) {
                    carreraTerminada = true;
                }
            }
        }

        int ganador = 0;
        
        //Localizo el índice del caballo que ha ganado.
        for (int i = 1; i < posiciones.length; i++) {
            if (posiciones[i] > posiciones[ganador]) {
                ganador = i;
            }
        }

        double premio = apuestas[ganador] * 3;
        double beneficio = premio - totalApostado;

        System.out.println("\n===== RESULTADO FINAL =====");
        System.out.println("Ganador: " + caballos[ganador]);
        System.out.println("Rondas disputadas: " + ronda);
        System.out.println("Total apostado: " + totalApostado + " €");
        System.out.println("Premio obtenido: " + premio + " €");
        System.out.println("Beneficio neto: " + beneficio + " €");

        teclado.close();
    }

    public static double realizarApuestas(Scanner teclado, String[] caballos, double[] apuestas) {

        double totalApostado = 0;
        String respuesta = "s";

        while (respuesta.equalsIgnoreCase("s") && totalApostado < 20) {

            System.out.println("\nCaballos disponibles:");

            for (int i = 0; i < caballos.length; i++) {
                System.out.println((i + 1) + ". " + caballos[i]);
            }

            System.out.println("\nTotal apostado: " + totalApostado + " €");
            System.out.println("Dinero restante: " + (20 - totalApostado) + " €");

            System.out.print("\nSeleccione caballo (1-5): ");
            int caballo = teclado.nextInt();

            System.out.print("Importe a apostar: ");
            double importe = teclado.nextDouble();

            teclado.nextLine();

            if (caballo < 1 || caballo > caballos.length) {
                System.out.println("Caballo no válido.");
            } else if (importe <= 0) {
                System.out.println("El importe debe ser positivo.");
            } else if (totalApostado + importe > 20) {
                System.out.println("Supera el límite de 20 €.");
            } else {
                apuestas[caballo - 1] += importe;
                totalApostado += importe;
                System.out.println("Apuesta registrada.");
            }

            if (totalApostado < 20) {
                System.out.print("\n¿Desea realizar otra apuesta? (s/n): ");
                respuesta = teclado.nextLine();
            }
        }

        return totalApostado;
    }
}