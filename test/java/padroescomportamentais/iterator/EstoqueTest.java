package padroescomportamentais.iterator;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class EstoqueTest {

    @Test
    void deveContarProdutosDisponiveis() {

        Loja loja = new Loja(
                new Produto("Notebook", true),
                new Produto("Mouse", false),
                new Produto("Teclado", true),
                new Produto("Monitor", true)
        );

        int resultado = Estoque.contarProdutosDisponiveis(loja);

        assertEquals(3, resultado);
    }

    @Test
    void deveContarTotalDeProdutos() {

        Loja loja = new Loja(
                new Produto("Notebook", true),
                new Produto("Mouse", false),
                new Produto("Teclado", true)
        );

        int resultado = Estoque.contarTotalProdutos(loja);

        assertEquals(3, resultado);
    }
}