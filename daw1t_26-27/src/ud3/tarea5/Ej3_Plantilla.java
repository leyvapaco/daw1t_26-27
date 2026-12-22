package ud3.tarea5;


class Ej3_Plantilla{
	
	//Devuelve el número de vehiculos así como la marca y modelos de cada uno
	public static void dameInfoCoches(String[][] datos) {
		System.out.println("Salida de dameInfoCoches:\n");
		//COMPLETAR
   	}
	
	//Devuelve la marca de un determinado modelo de coche
	public static String dameMarcaCoche(String[][] datos, String modelo) {
		String marca="";
		System.out.println("\nSalida de dameMarcaCoche:");
		
		//COMPLETAR
        	
        return(marca);
   	}
	
	
    public static void main( String args[] ) {

        String[][] coches = {{"kia","sportage"},{"renault","clio"},{"seat","toledo"},{"audi","A3"}}; 
              	
        dameInfoCoches(coches);  
        
        String modelo="sportage";
        String marca=dameMarcaCoche(coches,modelo); 
        System.out.println("\n Marca: "+marca+"\t Modelo: " +modelo);
    }
}
 