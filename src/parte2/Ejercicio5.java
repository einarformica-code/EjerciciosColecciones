package parte2;
import java.util.HashMap;
import java.util.Scanner;

public class Ejercicio5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
       
        HashMap<String, Double> series = new HashMap<>();

        int opcion;
        do {
            System.out.println("\n--- GESTIÓN DE SERIES DE TV ---");
            System.out.println("1. Agregar serie");
            System.out.println("2. Buscar serie");
            System.out.println("3. Eliminar serie");
            System.out.println("4. Salir");
            System.out.print("Opción: ");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1:
                    System.out.print("Nombre de la serie: ");
                    String nombre = sc.nextLine().trim();
                    System.out.print("Valoración (0.0 - 10.0): ");
                    double val = sc.nextDouble();
                    sc.nextLine();
                    series.put(nombre, val);
                    System.out.println("Serie añadida.");
                    break;
                case 2:
                    System.out.print("Nombre de la serie a buscar: ");
                    String buscar = sc.nextLine().trim();
                    if (series.containsKey(buscar)) {
                        System.out.printf("Valoración de '%s': %.1f%n", buscar, series.get(buscar));
                    } else {
                        System.out.println("Serie no encontrada.");
                    }
                    break;
                case 3:
                    System.out.print("Nombre de la serie a eliminar: ");
                    String eliminar = sc.nextLine().trim();
                    if (series.remove(eliminar) != null) {
                        System.out.println("Serie eliminada.");
                    } else {
                        System.out.println("Serie no encontrada.");
                    }
                    break;
                case 4:
                    System.out.println("Hasta luego.");
                    break;
                default:
                    System.out.println("Opción no válida.");
            }
        } while (opcion != 4);

        sc.close();
    }
}
