package ud3.tarea5;

class Ej3_Coches {

    // Devuelve el número de vehículos así como la marca y modelo de cada uno
    public static void dameInfoCoches(String[][] datos) {
        System.out.println("Salida de dameInfoCoches:\n");

        System.out.println("Número de vehículos: " + datos.length);

        for (int i = 0; i < datos.length; i++) {
            System.out.println("Marca: " + datos[i][0]
                    + "\t Modelo: " + datos[i][1]);
        }
    }

    // Devuelve la marca de un determinado modelo de coche
    public static String dameMarcaCoche(String[][] datos, String modelo) {
        String marca = "";
        System.out.println("\nSalida de dameMarcaCoche:");

        for (int i = 0; i < datos.length; i++) {
            if (datos[i][1].equalsIgnoreCase(modelo)) {
                marca = datos[i][0];
            }
        }

        return (marca);
    }

    public static void main(String args[]) {


        String[][] coches = {
            {"kia", "sportage"},
            {"renault", "clio"},
            {"seat", "toledo"},
            {"audi", "A3"}
        };

        dameInfoCoches(coches);

        String modelo = "sportage";
        String marca = dameMarcaCoche(coches, modelo);
        System.out.println("\n Marca: " + marca + "\t Modelo: " + modelo);
    }
}
 