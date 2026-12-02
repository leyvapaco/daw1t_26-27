package ud3.ejemplos;

import java.util.Scanner;

public class Futbol {
	
	public static void main(String[] args) {
	
	Scanner sc=new Scanner(System.in);
	
	final int MAX_JUGADORES=3;
	
	String [] jugadores = new String[MAX_JUGADORES];
	int [] goles = new int[MAX_JUGADORES];
	
	for (int i=0; i<jugadores.length; i++) {
		System.out.println("Jugador:");
		jugadores[i]=sc.next();
		System.out.println("Goles:");
		goles[i]=sc.nextInt();	
	}
	
	for (int i=0; i<jugadores.length; i++) 
		System.out.printf("A.Jugador: %s goles: %d%n",jugadores[i],goles[i]);
	
	System.out.printf("--------");
	
	System.out.println("El pichichi es: "+pichichi(jugadores,goles));
	
	//Otra forma de recorrer un array
	for (String jugador:jugadores) {
		System.out.printf("B.Jugador: %s%n",jugador);
	}
	
  }

	static String pichichi(String []nombres, int []numGoles) { //Suponemos para simplificar que no hay empate a goles

	  int indicePichichi=0;
	  
	  for (int i=1;i<numGoles.length; i++) {
		 if (numGoles[i]>numGoles[indicePichichi]) 
			 indicePichichi=i;
	  }
	  
	  nombres[0]="Courtois"; //¿Modifica o no modifica el array original?
	  		  
	  return nombres[indicePichichi];
  }
}
