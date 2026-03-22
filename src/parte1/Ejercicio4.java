package parte1;
import java.util.Random;
import java.util.TreeSet;

public class Ejercicio4 {
    public static void main(String[] args) {
        Random rand = new Random();
        TreeSet<Integer> conjunto = new TreeSet<>();

        while (conjunto.size() < 20) {
            conjunto.add(rand.nextInt(99)); 
        }

        System.out.println("20 números distintos menores que 100, ordenados:");
        System.out.println(conjunto);
    }
}
