package parte1;
import java.util.ArrayList;
import java.util.Random;

public class Ejercicio2 {
    public static void main(String[] args) {
        Random rand = new Random();
        int tamaño = 5 + rand.nextInt(6);
        ArrayList<Integer> lista = new ArrayList<>();

        for (int i = 0; i < tamaño; i++) {
            lista.add(rand.nextInt(101)); 
        }

        int suma = 0, max = lista.get(0), min = lista.get(0);
        for (int n : lista) {
            suma += n;
            if (n > max) max = n;
            if (n < min) min = n;
        }
        double media = (double) suma / lista.size();

        System.out.println("Lista: " + lista);
        System.out.println("Suma: " + suma);
        System.out.printf("Media: %.2f%n", media);
        System.out.println("Máximo: " + max);
        System.out.println("Mínimo: " + min);
    }
}
