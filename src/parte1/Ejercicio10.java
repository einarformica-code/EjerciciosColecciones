package parte1;
import java.util.HashMap;
import java.util.Scanner;

public class Ejercicio10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // HashMap: el orden no importa según el enunciado
        HashMap<String, Double> productos = new HashMap<>();

        int opcion;
        do {
            System.out.println("\n--- PRODUCTOS ---");
            System.out.println("1. Alta de producto");
            System.out.println("2. Baja de producto");
            System.out.println("4. Listar existencias");
            System.out.println("0. Salir");
            System.out.print("Opción: ");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1:
                    System.out.print("Nombre del producto: ");
                    String nombre = sc.nextLine().trim();
                    System.out.print("Precio: ");
                    double precio = sc.nextDouble();
                    sc.nextLine();
                    if (productos.containsKey(nombre)) {
                        System.out.println("El producto ya existe.");
                    } else {
                        productos.put(nombre, precio);
                        System.out.println("Producto añadido.");
                    }
                    break;

                case 2:
                    System.out.print("Nombre del producto a eliminar: ");
                    String borrar = sc.nextLine().trim();
                    if (productos.remove(borrar) != null) {
                        System.out.println("Producto eliminado.");
                    } else {
                        System.out.println("Producto no encontrado.");
                    }
                    break;

                case 4:
                    if (productos.isEmpty()) {
                        System.out.println("No hay productos registrados.");
                    } else {
                        System.out.println("Existencias:");
                        for (var entrada : productos.entrySet()) {
                            System.out.printf("  %-20s %.2f €%n", entrada.getKey(), entrada.getValue());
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
