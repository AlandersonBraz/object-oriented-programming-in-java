public class Exercise01 {

    public static void main(String[] args) {

        // Livro 1;
        Livro livro1 = new Livro();
        livro1.titulo = "A volta dos que não foram.";
        livro1.setPreco (100.00);

        // Livro 2;
        Livro livro2 = new Livro();
        livro2.titulo = "Amanhã eu vou lá hoje.";
        livro2.setPreco (100.00);

        // Saída dos livros no preço comum;
        System.out.println("         Livros à venda:\n");

        // Livro 01
        System.out.println("Livro 01: ");
        livro1.exibirDados();

        // Livro 02
        System.out.println("\nLivro 02: ");
        livro2.exibirDados();

        // Percentual de desconto para os livros;
        livro1.aplicarDesconto(10);
        livro2.aplicarDesconto(15);

        // Saída dos livros pós descontos;
        System.out.println("\n    Livros à venda com desconto:\n");

        // Livro 01
        System.out.println("Livro 01:");
        livro1.exibirDesconto(10);

        // Livro 02
        System.out.println("\nLivro 02:");
        livro2.exibirDesconto(15);
        
        System.out.println("\n        Obrigado e volte sempre!");
    }
}

class Livro {

    public String titulo;
    private double preco;

    public void setPreco(double preco) {
        this.preco = preco;
    }

    public void exibirDados() {

        System.out.println("\nTítulo: " + titulo + "\nPreço: R$ " + String.format("%.2f", this.preco) + " reais.");
    }

    public void aplicarDesconto(double percentual) {
        double valorDesconto = this.preco * (percentual / 100);
        this.preco = this.preco - valorDesconto;
    }

    public void exibirDesconto(double percentual) {

        System.out.println("\nTítulo: " + this.titulo + "\nCom " + (int)percentual + "% de desconto sai por: R$ " + String.format("%.2f", this.preco) + " reais.");
    }
}
