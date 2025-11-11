import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        // Lista de enteros
        List<Integer> numeros = new ArrayList<>();
        numeros.add(10);
        numeros.add(20);
        numeros.add(30);

        // Lista de cadenas
        List<String> nombres = new ArrayList<>();
        nombres.add("Maxi");
        nombres.add("Tomas");
        nombres.add("Eze");
        nombres.add("Enzo");

        System.out.println("Lista de números:");
        Util.imprimirLista(numeros);

        System.out.println("\nLista de nombres:");
        Util.imprimirLista(nombres);
    }
}
