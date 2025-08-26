import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

class Produto {
    String nome;
    int quantidade;

    public Produto(String nome, int quantidade) {
        this.nome = nome;
        this.quantidade = quantidade;
    }

    public String getNome() {
        return nome;
    }

    public int getQuantidade() {
        return quantidade;
    }
}

public class Main {
    public static void main(String[] args) {
        List<Produto> listaProdutos = new ArrayList<>();
        listaProdutos.add(new Produto("Notebook", 3));
        listaProdutos.add(new Produto("Mouse", 12));
        listaProdutos.add(new Produto("Teclado", 4));
        listaProdutos.add(new Produto("Monitor", 7));
        listaProdutos.add(new Produto("Impressora", 1));

        // 1. Listar produtos com quantidade inferior a 5 unidades (usando Stream)
        System.out.println("--- Produtos com quantidade inferior a 5 unidades ---");
        listaProdutos.stream()
                .filter(p -> p.getQuantidade() < 5)
                .forEach(p -> System.out.println(p.getNome() + ": " + p.getQuantidade() + " unidades"));

        System.out.println();

        // 2. Calcular a quantidade média em estoque (usando Stream)
        double quantidadeMedia = listaProdutos.stream()
                .mapToInt(Produto::getQuantidade)
                .average()
                .orElse(0.0);

        System.out.println("--- Quantidade média em estoque ---");
        System.out.printf("Quantidade média: %.2f unidades%n", quantidadeMedia);
    }
}