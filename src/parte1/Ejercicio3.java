package parte1;
import java.util.Random;
import java.util.TreeMap;

public class Ejercicio3 {
    public static void main(String[] args) {
        Random rand = new Random();
        // TreeMap con clave=valor y valor=frecuencia para mantener orden natural (ascendente)
        TreeMap<Integer, Integer> mapa = new TreeMap<>();

        for (int i = 0; i < 30; i++) {
            int n = 1 + rand.nextInt(10); // 1 a 10
            mapa.put(n, mapa.getOrDefault(n, 0) + 1);
        }

        System.out.println("Número -> Frecuencia:");
        for (var entrada : mapa.entrySet()) {
            System.out.println(entrada.getKey() + " -> " + entrada.getValue() + " veces");
        }
    }
}
