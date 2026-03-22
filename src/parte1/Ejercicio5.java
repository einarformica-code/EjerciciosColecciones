package parte1;
import java.util.LinkedHashSet;
import java.util.Scanner;

public class Ejercicio5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
     
        LinkedHashSet<String> nombres = new LinkedHashSet<>();

        System.out.println("Introduce nombres (escribe 'fin' para terminar):");
        while (true) {
            String nombre = sc.nextLine().trim();
            if (nombre.equalsIgnoreCase("fin")) break;
            if (!nombres.add(nombre)) {
                System.out.println("'" + nombre + "' ya existe, no se añade.");
            }
        }

        System.out.println("\nColección final (orden de inserción):");
        System.out.println(nombres);

        sc.close();
    }
}
