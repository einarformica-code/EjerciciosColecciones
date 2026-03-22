package parte2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Ejercicio1 {
    public static void main(String[] args) {
        List<Integer> original = new ArrayList<>();
        for (int i = 1; i <= 10; i++) original.add(i);

        List<Integer> mezclada = new ArrayList<>(original);
        Collections.shuffle(mezclada);

        System.out.println("Lista original: " + original);
        System.out.println("Lista mezclada: " + mezclada);
    }
}
