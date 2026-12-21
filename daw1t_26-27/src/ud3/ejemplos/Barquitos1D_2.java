package ud3.ejemplos;

import java.util.Random;
import java.util.Scanner;

public class Barquitos1D_2 {
	
	// Observa que los atributos estáticos pertenecen a toda la clase (son visibles en toda la clase)
	// por tanto pueden ser usados desde cualquier método de la misma 
	// sin necesidad de recibirlos como argumentos en la llamada al método

	
	static int TAM_TABLERO=14;
	static char[] tablero=new char[14];
	static final int MAX_INTENTOS=10;
	static int intentos=1;
	static int numBarcos=3;
	
	static Scanner sc=new Scanner(System.in);
	
	
	public static void main(String[] args) {
		inicializaTablero(); 
		colocaBarcos();
		imprimeTablero();
		
		do {
			if (dispara())  //Devuelve true si ha alcanzado un barco
				numBarcos--;
			intentos++;
			imprimeTablero();
			
		}while ((intentos<=MAX_INTENTOS)&&(numBarcos>0));
		
		if(numBarcos==0)
			System.out.println("\nLo conseguiste!!!");
		else 
			System.out.println("\nPerdiste!!!");
		
	}

	static boolean esPosicionValida(int pos, int tamBarco) {
		boolean esValida=false;
		
		switch (tamBarco) {
		case 1:		
			
			if (pos==0) {
				if ((tablero[pos]=='a')&&(tablero[pos+1]=='a'))
					esValida=true;
			}
			else if (pos==TAM_TABLERO-1) {
				 if ((tablero[pos]=='a')&&(tablero[pos-1]=='a'))
					esValida=true;
			}
			else if ((tablero[pos]=='a')&&(tablero[pos-1]=='a')&&(tablero[pos+1]=='a'))
					esValida=true;
			break;
			
		case 2:
			
				break;			
		}
	
		return(esValida);
		
	}
	
	static void colocaUnBarco(int tamanio) {
		boolean posValida=false;
		int posicion=0;
		Random random = new Random();
		
		while(!posValida) {
			posicion = random.nextInt(TAM_TABLERO);
			
			posValida=esPosicionValida(posicion,tamanio);
		}
		
		tablero[posicion]='B';
	}
	
	static void inicializaTablero() {
		for (int i=0;i<tablero.length;i++)
			tablero[i]='a';
	}
	
	static void imprimeTablero() {
		for(int posicion:tablero)
			System.out.printf("%c-",posicion);
	}
		
	static void colocaBarcos() {	

		
		// Coloca 3 barcos de 1 posición
		int tam=1;
		for (int i=0;i<3;i++)
			colocaUnBarco(tam);
		
		// Coloca 1 barco de 2 posiciones
		/*
		tam=2;
			colocaBarco(tam);*/	
	}

	static boolean dispara(){
		boolean alcanzado=false;
		
		System.out.println("\nDime posición (1-14):");
		
		int posicion=sc.nextInt()-1; //Ajustamos al rango [0-13]
		
		if (tablero[posicion]=='B'){
				tablero[posicion]='X';
				System.out.println("Hundido!!!");
				alcanzado=true;
		} else {
			tablero[posicion]='*'; //Marcamos la posición del disparo
			System.out.println("Agua!!!");
		}
		return(alcanzado);
	}
	
}
