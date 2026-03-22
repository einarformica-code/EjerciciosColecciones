package parte1;
import java.util.ArrayList;
import java.util.Scanner;

public class Ejercicio1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Integer> lista = new ArrayList<>();

        System.out.println("Introduce números enteros positivos (negativo para parar):");
        int num;
        while (true) {
            num = sc.nextInt();
            if (num < 0) break;
            lista.add(num);
        }

        System.out.println("Índices de elementos con valor par:");
        for (int i = 0; i < lista.size(); i++) {
            if (lista.get(i) % 2 == 0) {
                System.out.println("Índice " + i + " -> valor " + lista.get(i));
            }
        }

        sc.close();
    }
}
