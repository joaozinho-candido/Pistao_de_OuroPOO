import java.util.HashMap;
import java.util.Map;

public class Estoque {

    private Map<String, Integer> itens;

    public Estoque() {
        itens = new HashMap<>();
    }

    public void darEntrada(String sku, int quantidade) {
        int quantidadeAtual = itens.getOrDefault(sku, 0);
        itens.put(sku, quantidadeAtual + quantidade);
    }

    public boolean darBaixa(String sku, int quantidade) {
        int quantidadeAtual = itens.getOrDefault(sku, 0);

        if (quantidadeAtual >= quantidade) {
            itens.put(sku, quantidadeAtual - quantidade);
            return true;
        }

        return false;
    }

    public int consultarQuantidade(String sku) {
        return itens.getOrDefault(sku, 0);
    }
}