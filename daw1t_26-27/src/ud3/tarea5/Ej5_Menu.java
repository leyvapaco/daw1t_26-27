package ud3.tarea5;

public class Ej5_Menu {

    // Rellena el menú con datos ficticios
	// Por ejemplo, en "Pollo asado,12,C":
	//     Pollo asado → El nombre del plato.
	//     12 → El precio (como número entero, sin el símbolo €).
	//     C → El tipo de plato: C (Carne) o V (Vegetariano / sin carne).
	
    static void rellenaMenu(String[][] menu) {
        String[][] platos = {
            // Menú 0 → Desayuno
            {"Tostada,2,V", "Tortilla,5,C", "Fruta,3,V"},
            // Menú 1 → Almuerzo
            {"Gazpacho,6,V", "Pollo asado,12,C","Croquetas jamón,8,C", "Natillas,4,V"},
            // Menú 2 → Cena
            {"Crema de verduras,7,V", "Pizza,12,C", "Brownie,5,V"}
        };

        for (int i = 0; i < menu.length; i++) {
            for (int j = 0; j < menu[i].length; j++) {
                menu[i][j] = platos[i][j];
            }
        }
    }

    // Muestra el menú completo
    static void muestraMenu(String[][] menu) {
        for (int i = 0; i < menu.length; i++) {
            System.out.println("\n--- Menú " + i + " ---");
            for (int j = 0; j < menu[i].length; j++) {
                System.out.println("Categoría " + j + " → " + menu[i][j]);
            }
        }
    }

    // Calcula el precio medio de platos de un tipo en un menú concreto
    // tipoMenu: (0,1,2) - Desayuno, Almuerzo, Cena 
    // tipoPlato: C: Carne V: vegano
    // Ejemplo. Menu 0: {"Tostada,2,V", "Tortilla,5,C", "Fruta,3,V"}
    
    static int calculaPrecioMedio(String[][] menu, int tipoMenu, char tipoPlato) {
        int suma = 0, contador = 0;

        for (int j = 0; j < menu[tipoMenu].length; j++) {
            String[] datos = menu[tipoMenu][j].split(","); //Depura para entender bien esto
            int precio = Integer.parseInt(datos[1]); // String → int
            char tipo = datos[2].charAt(0);          // String → char

            if (tipo == tipoPlato) {
                suma += precio;
                contador++;
            }
        }
        return contador == 0 ? 0 : suma / contador; //Evitamos división por cero.
    }

    public static void main(String[] args) {
        // Menús=3 (Desayuno, Almuerzo, Cena), Categorías=3 (Entrante, Principal, Postre)
        String[][] menu = new String[3][3];

        rellenaMenu(menu);
        muestraMenu(menu);

        int media = calculaPrecioMedio(menu, 1, 'C'); // Almuerzo, platos de carne  (pollo y croquetas)
        System.out.println("\nPrecio medio en Almuerzo (carne): " + media);
    }
}
