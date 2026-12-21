package ud3.ejemplos;

import java.util.Random;
import java.util.Scanner;

//Versión en la que el tablero no es estatica y lo pasamos como argumento al llamar los métodos.

public class Barquitos1D_b {

    static int TAM_TABLERO = 14;
    static final int MAX_INTENTOS = 10;
    static int intentos = 1;
    static int numBarcos = 3;

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        char[] tablero = new char[TAM_TABLERO];

        inicializaTablero(tablero);
        colocaBarcos(tablero);
        imprimeTablero(tablero);

        do {
            if (dispara(tablero))
                numBarcos--;

            intentos++;
            imprimeTablero(tablero);

        } while ((intentos <= MAX_INTENTOS) && (numBarcos > 0));

        if (numBarcos == 0)
            System.out.println("\nLo conseguiste!!!");
        else
            System.out.println("\nPerdiste!!!");
    }

    static boolean esPosicionValida(char[] tablero, int pos, int tamBarco) {

        boolean esValida = false;

        switch (tamBarco) {

        case 1:

            if (pos == 0) {

                if ((tablero[pos] == 'a')
                        && (tablero[pos + 1] == 'a'))
                    esValida = true;

            } else if (pos == TAM_TABLERO - 1) {

                if ((tablero[pos] == 'a')
                        && (tablero[pos - 1] == 'a'))
                    esValida = true;

            } else if ((tablero[pos] == 'a')
                    && (tablero[pos - 1] == 'a')
                    && (tablero[pos + 1] == 'a'))
                esValida = true;

            break;

        case 2:
            break;
        }

        return esValida;
    }

    static void colocaUnBarco(char[] tablero, int tamanio) {

        boolean posValida = false;
        int posicion = 0;
        Random random = new Random();

        while (!posValida) {

            posicion = random.nextInt(TAM_TABLERO);

            posValida = esPosicionValida(tablero, posicion, tamanio);
        }

        tablero[posicion] = 'B';
    }

    static void inicializaTablero(char[] tablero) {

        for (int i = 0; i < tablero.length; i++)
            tablero[i] = 'a';
    }

    static void imprimeTablero(char[] tablero) {

        System.out.println();

        for (char posicion : tablero)
            System.out.printf("%c-", posicion);

        System.out.println();
    }

    static void colocaBarcos(char[] tablero) {

        // Coloca 3 barcos de 1 posición

        int tam = 1;

        for (int i = 0; i < 3; i++)
            colocaUnBarco(tablero, tam);

        // Coloca 1 barco de 2 posiciones
        /*
        tam = 2;
        colocaBarco(tablero, tam);
        */
    }

    static boolean dispara(char[] tablero) {

        boolean alcanzado = false;

        System.out.println("\nDime posición (1-14):");

        int posicion = sc.nextInt() - 1; // Ajustamos al rango [0-13]

        if (tablero[posicion] == 'B') {

            tablero[posicion] = 'X';
            System.out.println("Hundido!!!");
            alcanzado = true;

        } else {

            tablero[posicion] = '*';
            System.out.println("Agua!!!");
        }

        return alcanzado;
    }
}
