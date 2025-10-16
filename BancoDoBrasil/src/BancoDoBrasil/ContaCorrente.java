package BancoDoBrasil;

public class ContaCorrente extends Conta implements ITributavel {

    public ContaCorrente(int numero, String cliente) {
        super(numero, cliente);
    }

    @Override
    public void sacar(double valor) {
        double taxa = valor * 0.05;
        double total = valor + taxa;

        if (saldo >= total) {
            saldo -= total;
            System.out.println("Saque de R$" + valor + " realizado com taxa de R$" + taxa);
        } else {
            System.out.println("Saldo insuficiente para saque!");
        }
    }

    @Override
    public void transferir(Conta destino, double valor) {
        double taxa = valor * 0.05;
        double total = valor + taxa;

        if (saldo >= total) {
            saldo -= total;
            destino.depositar(valor);
            System.out.println("Transferência de R$" + valor + " realizada (taxa: R$" + taxa + ")");
        } else {
            System.out.println("Saldo insuficiente para transferência!");
        }
    }

    public double calculaTributos() {
        return saldo * 0.01;
    }
}
