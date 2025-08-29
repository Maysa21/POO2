public class Produto {
    private String nome;
    private double preco;

    public Produto(String nome, double preco) {
        this.nome = nome;
        setPreco(preco);
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        if (preco <= 0 ) {
            System.out.println("O preco é inválido!");
        }
        else {
            this.preco = preco;
        }

    }

    public void exibirInfo() {
        System.out.println("Produto: " + nome + " | Preço: R$ " + preco);
    }
}
    
    
 


