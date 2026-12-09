package ud3.ejemplos;

public class EjemploMatrizStrings2 {
    public static void main(String[] args) {
        String[][] alumnos = {
            {"Diego", "Programación"},
            {"Natalia", "Bases de Datos"},
            {"Mario", "Sistemas"}
        };

        for (int i = 0; i < alumnos.length; i++) {
            System.out.println("Alumno: " + alumnos[i][0] + 
                               " | Módulo: " + alumnos[i][1]);
        }
    }
}
