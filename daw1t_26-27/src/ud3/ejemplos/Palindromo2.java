package ud3.ejemplos;

import ud3.ejemplos.NoValidaException;

public class Palindromo2 {
	

	public static boolean esPalindromo(String texto) throws NoValidaException{
		String original="";
		String copia="";
		Character letra;
	
		original=texto.replaceAll(" ", "");
		
		for (int i=original.length()-1;i>=0;i--) {
			letra=original.toLowerCase().charAt(i);
			
			if (Character.isDigit(letra))
				throw new NoValidaException("Cadena no válida");
			
				copia=copia+letra;
		}
	
		if (original.equalsIgnoreCase(copia))
			return true;
		else return false;
	}
	
    public static void main(String[] args) {
        String cadena = "Dabale arroz a la zorra el abad";
        
        try {
        	System.out.println(esPalindromo(cadena));
        }catch (NoValidaException e) {
        	System.out.println("Error: " + e.getMessage());
        }
    }

}