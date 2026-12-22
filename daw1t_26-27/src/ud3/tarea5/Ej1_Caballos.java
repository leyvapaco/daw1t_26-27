package ud3.tarea5;

import java.util.Random;

public class Ej1_Caballos {

    public static void main(String[] args) {

        String[] caballos = {
                "Rayo",
                "Pegaso",
                "Trueno",
                "Relampago",
                "Tornado"
        };

        int[] posiciones = new int[caballos.length];

        Random random = new Random();

        boolean carreraTerminada = false;
        int ronda = 0;

        System.out.println("===== CARRERA DE CABALLOS =====");

        while (!carreraTerminada) {

            ronda++;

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

        for (int i = 1; i < posiciones.length; i++) {
            if (posiciones[i] > posiciones[ganador]) {
                ganador = i;
            }
        }

        System.out.println("\n¡La carrera ha terminado!");
        System.out.println("\nGanador: " + caballos[ganador]);
        System.out.println("Rondas disputadas: " + ronda);
    }
}