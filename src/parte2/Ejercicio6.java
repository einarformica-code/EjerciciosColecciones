package parte2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

public class Ejercicio6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        HashMap<String, ArrayList<String>> libreta = new HashMap<>();

        int opcion;
        do {
            System.out.println("\n--- LIBRETA DE DIRECCIONES ---");
            System.out.println("1. Añadir persona");
            System.out.println("2. Añadir teléfono a una persona");
            System.out.println("3. Mostrar teléfonos de una persona");
            System.out.println("4. Eliminar teléfono de una persona");
            System.out.println("5. Eliminar una persona");
            System.out.println("0. Salir");
            System.out.print("Opción: ");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1:
                    System.out.print("Nombre de la persona: ");
                    String nueva = sc.nextLine().trim();
                    if (libreta.containsKey(nueva)) {
                        System.out.println("La persona ya existe.");
                    } else {
                        libreta.put(nueva, new ArrayList<>());
                        System.out.println("Persona añadida.");
                    }
                    break;

                case 2:
                    System.out.print("Nombre de la persona: ");
                    String persona2 = sc.nextLine().trim();
                    if (!libreta.containsKey(persona2)) {
                        System.out.println("Persona no encontrada.");
                    } else {
                        System.out.print("Teléfono a añadir: ");
                        String tel = sc.nextLine().trim();
                        libreta.get(persona2).add(tel);
                        System.out.println("Teléfono añadido.");
                    }
                    break;

                case 3:
                    System.out.print("Nombre de la persona: ");
                    String persona3 = sc.nextLine().trim();
                    if (!libreta.containsKey(persona3)) {
                        System.out.println("Persona no encontrada.");
                    } else {
                        ArrayList<String> tels = libreta.get(persona3);
                        if (tels.isEmpty()) {
                            System.out.println(persona3 + " no tiene teléfonos registrados.");
                        } else {
                            System.out.println("Teléfonos de " + persona3 + ": " + tels);
                        }
                    }
                    break;

                case 4:
                    System.out.print("Nombre de la persona: ");
                    String persona4 = sc.nextLine().trim();
                    if (!libreta.containsKey(persona4)) {
                        System.out.println("Persona no encontrada.");
                    } else {
                        ArrayList<String> lista4 = libreta.get(persona4);
                        if (lista4.isEmpty()) {
                            System.out.println("No hay teléfonos para eliminar.");
                        } else {
                            System.out.println("Teléfonos actuales: " + lista4);
                            System.out.print("Teléfono a eliminar: ");
                            String telBorrar = sc.nextLine().trim();
                            if (lista4.remove(telBorrar)) {
                                System.out.println("Teléfono eliminado.");
                            } else {
                                System.out.println("Teléfono no encontrado.");
                            }
                        }
                    }
                    break;

                case 5:
                    System.out.print("Nombre de la persona a eliminar: ");
                    String eliminar5 = sc.nextLine().trim();
                    if (libreta.remove(eliminar5) != null) {
                        System.out.println("Persona eliminada.");
                    } else {
                        System.out.println("Persona no encontrada.");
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
