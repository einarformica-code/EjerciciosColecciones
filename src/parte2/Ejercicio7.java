package parte2;
import java.util.HashSet;
import java.util.Scanner;
import java.util.TreeMap;

public class Ejercicio7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
       
        TreeMap<Integer, HashSet<String>> mapa = new TreeMap<>();

        System.out.println("Introduce palabras (escribe 'fin' para terminar):");
        while (true) {
            String palabra = sc.nextLine().trim();
            if (palabra.equalsIgnoreCase("fin")) break;
            if (palabra.isEmpty()) continue;

            int longitud = palabra.length();
            mapa.computeIfAbsent(longitud, k -> new HashSet<>()).add(palabra);
        }

        System.out.println("\nClasificación por longitud:");
        for (var entrada : mapa.entrySet()) {
            System.out.println("Longitud " + entrada.getKey() + ": " + entrada.getValue());
        }

        sc.close();
    }
}
