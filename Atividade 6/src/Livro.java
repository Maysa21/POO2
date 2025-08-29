public class Livro {
    private String titulo;
    private String autor;
    private boolean disponivel;

    public Livro (String titulo, String autor) {
        this.titulo = titulo;
        this.autor = autor;
        this.disponivel = true;
    }

    public String getTitulo() {
        return titulo;
    }

    public boolean isDiponivel() {
        return disponivel;
    }

    public void emprestar() {
        if (disponivel) {
            disponivel = false;
            System.out.println("O livro " + titulo + " foi emprestado com sucesso!");
        }
        else {
            System.out.println("O livro " + titulo + " não está disponível");
        }
    }

    public void devolverLivro() {
        disponivel = true;
        System.out.println("O livro " + titulo + " foi devolvido com sucesso!");
    }

    public void mostrarInfo() {
    String status = (disponivel ? "Disponível" : "Emprestado");
    System.out.println("Título: " + titulo + " | Status: " + status);
}

}
