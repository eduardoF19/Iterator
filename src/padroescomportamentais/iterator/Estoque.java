package padroescomportamentais.iterator;

import java.util.Iterator;

public class Estoque {

    public static Integer contarProdutosDisponiveis(Loja loja) {
        int quantidade = 0;

        for (Produto produto : loja) {
            if (produto.isDisponivel()) {
                quantidade++;
            }
        }
        return quantidade;
    }

    public static Integer contarTotalProdutos(Loja loja) {
        int quantidade = 0;

        for (Iterator p = loja.iterator(); p.hasNext(); ) {
            quantidade++;
            p.next();
        }
        return quantidade;
    }
}
