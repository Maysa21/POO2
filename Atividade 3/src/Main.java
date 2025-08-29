public class Main {
    public static void main(String[] args) {
        ContaBancaria conta = new ContaBancaria(123,500);
        conta.depositar(200);
        conta.sacar(30);
        conta.sacar(50);

        System.out.println("Saldo final: R$ " + conta.getSaldo());

    }
}
