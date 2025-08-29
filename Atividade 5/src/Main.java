public class Main {
    public static void main(String[] args) {
        Endereco endereco1 = new Endereco("Av.arterial 5-A", 333);
        Endereco endereco2 = new Endereco("Barão do rio Branco ", 24);

        Pessoa pessoa1 = new Pessoa("Maysa",20,endereco1);
        Pessoa pessoa2 = new Pessoa("Larissa", 18, endereco2);

        pessoa1.mostrarDados();
        pessoa2.mostrarDados();

    }
}
