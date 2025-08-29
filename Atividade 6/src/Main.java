public class Main {
    public static void main(String[] args) {
        Biblioteca biblioteca = new Biblioteca(3);

        Livro l1 = new Livro("O Pequeno príncipe ", "Antoine de Saint-Exupéry");
        Livro l2 = new Livro("Para todos os garotos que já amei", "Jenny Han");
        Livro l3 = new Livro("O diário de Anne Frank", "Anne Frank");

        biblioteca.adicionarLivro(l1);
        biblioteca.adicionarLivro(l2);
        biblioteca.adicionarLivro(l3);

        biblioteca.mostrarLivros();
        biblioteca.emprestarLivro("O pequeno príncipe");
        biblioteca.devolverLivro("O Pequeno prícipe");
        biblioteca.mostrarLivros();
    }
}
