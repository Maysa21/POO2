public class Main {
    public static void main(String[] args) {
        Carro carro = new Carro();

        carro.setMarca("Jeep");
        carro.setAno(2024);

        System.out.println("A marca do carro é: " + carro.getMarca());
        System.out.println("O ano do carro é: " + carro.getAno());
    }
}
