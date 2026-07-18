public class Produto implements Comparable<Produto> {

    private String nome;
    private double preco;

    public Produto(String nome, double preco) {
        this.nome = nome;
        this.preco = preco;
    }

    public String getNome() {
        return nome;
    }

    public double getPreco() {
        return preco;
    }

    // Define a ordenação natural dos produtos: do menor para o maior preço
    @Override
    public int compareTo(Produto outroProduto) {
        return Double.compare(this.preco, outroProduto.preco);
    }

    @Override
    public String toString() {
        return "Produto: " + nome + " | Preço: R$ " + String.format("%.2f", preco);
    }
}