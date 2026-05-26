package padroescomportamentais.iterator;

public class Produto {

    private String nome;
    private boolean disponivel;

    public Produto(String nome, boolean disponivel) {
        this.nome = nome;
        this.disponivel = disponivel;
    }

    public String getNome() {
        return nome;
    }

    public boolean isDisponivel() {
        return disponivel;
    }
}