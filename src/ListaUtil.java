import java.util.Collections;
import java.util.List;

public class ListaUtil {

    // Método genérico: recebe uma lista de qualquer tipo que implemente Comparable,
    // ordena com Collections.sort e imprime os itens
    public static <T extends Comparable<T>> void ordenarExibir(List<T> lista) {
        Collections.sort(lista);

        System.out.println("Lista ordenada:");
        for (T item : lista) {
            System.out.println(item);
        }
    }
}
