package parte1;
import java.util.Scanner;
import java.util.TreeSet;

public class Ejercicio6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
      
        TreeSet<String> nombres = new TreeSet<>();

        System.out.println("Introduce nombres (escribe 'fin' para terminar):");
        while (true) {
            String nombre = sc.nextLine().trim();
            if (nombre.equalsIgnoreCase("fin")) break;
            if (!nombres.add(nombre)) {
                System.out.println("'" + nombre + "' ya existe, no se añade.");
            }
        }

        System.out.println("\nColección final (orden alfabético):");
        System.out.println(nombres);

        sc.close();
    }
}
