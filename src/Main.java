import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        List<Produto> produtos = new ArrayList<>();

        produtos.add(new Produto("Notebook", 3500.00));
        produtos.add(new Produto("Mouse", 45.90));
        produtos.add(new Produto("Teclado", 129.99));
        produtos.add(new Produto("Monitor", 899.00));

        ListaUtil.ordenarExibir(produtos);
    }
}