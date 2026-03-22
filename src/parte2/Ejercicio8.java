package parte2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

public class Ejercicio8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        HashMap<String, ArrayList<String>> tareas = new HashMap<>();

        int opcion;
        do {
            System.out.println("\n--- LISTA DE TAREAS POR CATEGORÍAS ---");
            System.out.println("1. Añadir tarea");
            System.out.println("2. Eliminar tarea");
            System.out.println("3. Listar tareas de una categoría");
            System.out.println("4. Listar todas las categorías y tareas");
            System.out.println("0. Salir");
            System.out.print("Opción: ");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1:
                    System.out.print("Categoría (ej. trabajo, personal): ");
                    String cat1 = sc.nextLine().trim().toLowerCase();
                    System.out.print("Tarea: ");
                    String tarea1 = sc.nextLine().trim();
                    tareas.computeIfAbsent(cat1, k -> new ArrayList<>()).add(tarea1);
                    System.out.println("Tarea añadida en '" + cat1 + "'.");
                    break;

                case 2:
                    System.out.print("Categoría: ");
                    String cat2 = sc.nextLine().trim().toLowerCase();
                    if (!tareas.containsKey(cat2) || tareas.get(cat2).isEmpty()) {
                        System.out.println("No hay tareas en esa categoría.");
                    } else {
                        System.out.println("Tareas en '" + cat2 + "': " + tareas.get(cat2));
                        System.out.print("Tarea a eliminar: ");
                        String tarea2 = sc.nextLine().trim();
                        if (tareas.get(cat2).remove(tarea2)) {
                            System.out.println("Tarea eliminada.");
                        } else {
                            System.out.println("Tarea no encontrada.");
                        }
                    }
                    break;

                case 3:
                    System.out.print("Categoría: ");
                    String cat3 = sc.nextLine().trim().toLowerCase();
                    if (!tareas.containsKey(cat3) || tareas.get(cat3).isEmpty()) {
                        System.out.println("No hay tareas en esa categoría.");
                    } else {
                        System.out.println("Tareas en '" + cat3 + "':");
                        for (String t : tareas.get(cat3)) {
                            System.out.println("  - " + t);
                        }
                    }
                    break;

                case 4:
                    if (tareas.isEmpty()) {
                        System.out.println("No hay tareas registradas.");
                    } else {
                        for (var entrada : tareas.entrySet()) {
                            System.out.println("[" + entrada.getKey().toUpperCase() + "]");
                            if (entrada.getValue().isEmpty()) {
                                System.out.println("  (sin tareas)");
                            } else {
                                for (String t : entrada.getValue()) {
                                    System.out.println("  - " + t);
                                }
                            }
                        }
                    }
                    break;

                case 0:
                    System.out.println("Hasta luego.");
                    break;
                default:
                    System.out.println("Opción no válida.");
            }
        } while (opcion != 0);

        sc.close();
    }
}
