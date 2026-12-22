package ud3.tarea5;

/*
 * TAREA: Gestión de menús en un array bidimensional String[3][3].
 * - Filas: 0=Desayuno, 1=Almuerzo, 2=Cena | Columnas: 0=Entrante, 1=Principal, 2=Postre.
 * - Formato de cada celda: "Nombre,Precio,Tipo" (Tipo: 'C' Carne, 'V' Vegetariano).
 *
 * Completa los siguientes métodos sin modificar el main:
 * 1. rellenaMenu: Copia los datos del array auxiliar 'platos' en 'menu'.
 * 2. muestraMenu: Muestra por consola cada menú y sus categorías.
 * 3. calculaPrecioMedio: Devuelve el precio medio (entero) de los platos de un 'tipoPlato'
 *    en un 'tipoMenu' concreto (usa split(",") e Integer.parseInt()).
 */

public class Ej5_Plantilla {

    // Rellena el array menu a partir del array platos definido
	// Por ejemplo, en "Pollo asado,12,C":
	//     Pollo asado → El nombre del plato.
	//     12 → El precio (como número entero, sin el símbolo €).
	//     C → El tipo de plato: C (Carne) o V (Vegetariano / sin carne).
	
    static void rellenaMenu(String[][] menu) {
        String[][] platos = {
            // Menú 0 → Desayuno
            {"Tostada,2,V", "Tortilla,5,C", "Fruta,3,V"},
            // Menú 1 → Almuerzo
            {"Gazpacho,6,V", "Pollo asado,12,C", "Natillas,4,V"},
            // Menú 2 → Cena
            {"Crema de verduras,7,V", "Pizza,12,C", "Brownie,5,V"}
        };

        //COMPLETAR usando bucle anidado
    }

    // Muestra el menú completo
    static void muestraMenu(String[][] menu) {

    	//COMPLETAR
    }

    // Calcula el precio medio de platos de un tipo en un menú concreto
    // tipoMenu: (0,1,2) - Desayuno, Almuerzo, Cena 
    // tipoPlato: C: Carne V: vegano
    
    static int calculaPrecioMedio(String[][] menu, int tipoMenu, char tipoPlato) {
        int suma = 0, contador = 0;

    	//COMPLETAR
        
        return contador == 0 ? 0 : suma / contador;
    }

    public static void main(String[] args) {
        // Menús=3 (Desayuno, Almuerzo, Cena), Categorías=3 (Entrante, Principal, Postre)
        String[][] menu = new String[3][3];

        rellenaMenu(menu);
        muestraMenu(menu);

        int media = calculaPrecioMedio(menu, 1, 'C'); // Almuerzo, platos de carne
        System.out.println("\nPrecio medio en Almuerzo (carne): " + media);
    }
}
