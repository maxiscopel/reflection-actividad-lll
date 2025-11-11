import java.util.List;

public class Util {
    // Método genérico que imprime cualquier lista
    public static <T> void imprimirLista(List<T> lista) {
        for (T elemento : lista) {
            System.out.println(elemento);
        }
    }
}
