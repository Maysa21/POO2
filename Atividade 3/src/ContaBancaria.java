public class ContaBancaria{
    private int numeroConta;
    private double saldo;

    public ContaBancaria(int numeroConta, double saldoInicial){
        this.numeroConta = numeroConta;
        this.saldo = saldoInicial;
    }
    public void depositar(double valor) {
        if (valor > 0) {
            saldo += valor;
            System.out.println("Um depósito de R$ " + valor + " foi realizado." + "Seu saldo atual é de: " + saldo);
        }
        else {
            System.out.println("Depósito inválido!");
        }
    }
     public void sacar(double valor) {
        if (valor > 0 && valor <= saldo) {
            saldo -= valor;
            System.out.println("Saque no valor de R$ " + valor + " realizado." + "Saldo atual: " + saldo);
        } else {
            System.out.println("Saldo insuficiente/valor inválido!");
        }
    }
    public double getSaldo() {
            return saldo;
        }
}
