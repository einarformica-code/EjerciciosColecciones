package parte2;
import java.util.LinkedHashSet;
import java.util.Random;

public class Ejercicio2 {
    public static void main(String[] args) {
        Random rand = new Random();
        
        LinkedHashSet<Integer> numeros = new LinkedHashSet<>();

        while (numeros.size() < 10) {
            numeros.add(1 + rand.nextInt(20));
        }

        System.out.println("10 números únicos del 1 al 20 (orden de inserción):");
        System.out.println(numeros);
    }
}
