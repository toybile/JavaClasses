package _2nd_class;

public class Produto {
    
    private String nome;
    private Double preco;
    private Integer estoque;

    // Constructor com 3 atributos e 3 parâmetros
    public Produto(String nome, Double preco, Integer estoque) {
        this.nome = nome;
        this.preco = preco;
        this.estoque = estoque;
    }

    // Constructor com 1 atributo e 3 parâmetros
    public Produto(String nome) {
        this.nome = nome;
        this.preco = 0.0;
        this.estoque = 0;
    }

    // Métodos get/set para o atributo nome;
    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }

    // Métodos get/set para o atribbuto preco
    public Double getPreco() {
        return preco;
    }
    public void setPreco(Double preco) {
        this.preco = preco;
    }

    // Métodos get/set para o atributo estoque
    public Integer getEstoque() {
        return estoque;
    }
    public void setEstoque(Integer estoque) {
        this.estoque = estoque;
    }
}