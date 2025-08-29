public class Biblioteca {
    private Livro[] livros;
    private int contador;

    public Biblioteca(int capacidade) {
        livros = new Livro[capacidade];
        contador = 0;
    }

    public void adicionarLivro(Livro livro) {
        if (contador < livros.length) {
            livros[contador] = livro;
            contador++;
            System.out.println("O livro " + livro.getTitulo() + " foi adicionado a biblioteca.");
        }
        else {
            System.out.println("Não há mais espaço na biblioteca.");
        }
    }

    public void emprestarLivro(String titulo) {
        for (int i = 0; i < contador; i++) {
            if (livros[i].getTitulo().equalsIgnoreCase(titulo)) {
                livros[i].emprestar();
                return;
            }
        }
        System.out.println("O livro " + titulo + " não foi encontrado.");
    }

    public void mostrarLivros() {
        if (contador == 0) {
            System.out.println("Nenhum livro cadastrado.");
        }
        else {
            for (int i = 0; i < contador; i++) {
                livros[i].mostrarInfo();
            }
        }
    }

    public void devolverLivro(String titulo) {
        System.out.println("O livro " + titulo + " foi devolvido com sucesso!");
    }
}