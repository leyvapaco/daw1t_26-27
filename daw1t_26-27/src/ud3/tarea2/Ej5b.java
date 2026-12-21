package ud3.tarea2;

import java.util.Scanner;

public class Ej5b {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String cadena="";
		
		System.out.println("Introduce cadena: ");
		cadena=sc.nextLine();
		String cadenaSinVocales="";
		
		int numEspacios=0;
		
		for (int i=0;i<cadena.length();i++) {
			
			Character letra=cadena.charAt(i);
			switch (Character.toLowerCase(letra)) {
				case 'a', 'á', 'e', 'é', 'i', 'í', 'o', 'ó', 'u', 'ú':
				break;
			
				default:
					cadenaSinVocales+=letra;
			}
		}
		
		System.out.println(cadenaSinVocales);
	
	}
}
