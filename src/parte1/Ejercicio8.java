package parte1;
import java.util.HashMap;
import java.util.Scanner;

public class Ejercicio8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        HashMap<String, String> usuarios = new HashMap<>();

        int opcion;
        do {
            System.out.println("\n--- CONTROL DE ACCESO ---");
            System.out.println("1. Registro");
            System.out.println("2. Login");
            System.out.println("0. Salir");
            System.out.print("Opción: ");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1:
                    System.out.print("Nombre de usuario: ");
                    String nuevoUsuario = sc.nextLine().trim();
                    System.out.print("Contraseña: ");
                    String nuevaPass = sc.nextLine().trim();
                    if (usuarios.containsKey(nuevoUsuario)) {
                        System.out.println("El usuario '" + nuevoUsuario + "' ya existe.");
                    } else {
                        usuarios.put(nuevoUsuario, nuevaPass);
                        System.out.println("Usuario registrado correctamente.");
                    }
                    break;

                case 2:
                    System.out.print("Nombre de usuario: ");
                    String usuario = sc.nextLine().trim();
                    boolean acceso = false;
                    for (int intentos = 1; intentos <= 3; intentos++) {
                        System.out.print("Contraseña (intento " + intentos + "/3): ");
                        String pass = sc.nextLine().trim();
                        if (usuarios.containsKey(usuario) && usuarios.get(usuario).equals(pass)) {
                            System.out.println("Ha accedido al área restringida.");
                            acceso = true;
                            break;
                        } else {
                            System.out.println("Credenciales incorrectas.");
                        }
                    }
                    if (!acceso) {
                        System.out.println("Lo siento, no tiene acceso al área restringida.");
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
