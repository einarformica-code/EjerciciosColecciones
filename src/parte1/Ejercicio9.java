package parte1;

import java.util.Scanner;
import java.util.TreeMap;

public class Ejercicio9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        TreeMap<Integer, Integer> numeros = new TreeMap<>();
        TreeMap<Integer, Integer> estrellas = new TreeMap<>();

        char continuar;
        do {
            System.out.println("\n--- REGISTRO EUROMILLÓN ---");
            System.out.println("Introduce los 5 números del sorteo (1-50):");
            for (int i = 1; i <= 5; i++) {
                System.out.print("Número " + i + ": ");
                int n = sc.nextInt();
                numeros.put(n, numeros.getOrDefault(n, 0) + 1);
            }

            System.out.println("Introduce las 2 estrellas del sorteo (1-12):");
            for (int i = 1; i <= 2; i++) {
                System.out.print("Estrella " + i + ": ");
                int e = sc.nextInt();
                estrellas.put(e, estrellas.getOrDefault(e, 0) + 1);
            }
            sc.nextLine();

            System.out.println("\nFrecuencia de números:");
            for (var entrada : numeros.entrySet()) {
                System.out.println("  " + entrada.getKey() + " -> " + entrada.getValue() + " vez/veces");
            }

            System.out.println("Frecuencia de estrellas:");
            for (var entrada : estrellas.entrySet()) {
                System.out.println("  " + entrada.getKey() + " -> " + entrada.getValue() + " vez/veces");
            }

            System.out.print("\n¿Registrar otro sorteo? (s/n): ");
            continuar = sc.nextLine().trim().toLowerCase().charAt(0);
        } while (continuar == 's');

        sc.close();
    }
}
