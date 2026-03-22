package parte2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class Ejercicio4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<String> nombres = new ArrayList<>();

        int opcion;
        do {
            System.out.println("\n--- GESTIÓN DE NOMBRES ---");
            System.out.println("1. Añadir nuevo nombre a la lista");
            System.out.println("2. Eliminar un nombre específico");
            System.out.println("3. Ordenar la lista alfabéticamente");
            System.out.println("4. Buscar si un nombre está en la lista");
            System.out.println("5. Salir");
            System.out.print("Opción: ");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1:
                    System.out.print("Nombre a añadir: ");
                    nombres.add(sc.nextLine().trim());
                    System.out.println("Nombre añadido. Lista: " + nombres);
                    break;
                case 2:
                    System.out.print("Nombre a eliminar: ");
                    String eliminar = sc.nextLine().trim();
                    if (nombres.remove(eliminar)) {
                        System.out.println("Nombre eliminado. Lista: " + nombres);
                    } else {
                        System.out.println("Nombre no encontrado.");
                    }
                    break;
                case 3:
                    Collections.sort(nombres);
                    System.out.println("Lista ordenada: " + nombres);
                    break;
                case 4:
                    System.out.print("Nombre a buscar: ");
                    String buscar = sc.nextLine().trim();
                    if (nombres.contains(buscar)) {
                        System.out.println("'" + buscar + "' SÍ está en la lista.");
                    } else {
                        System.out.println("'" + buscar + "' NO está en la lista.");
                    }
                    break;
                case 5:
                    System.out.println("Hasta luego.");
                    break;
                default:
                    System.out.println("Opción no válida.");
            }
        } while (opcion != 5);

        sc.close();
    }
}
