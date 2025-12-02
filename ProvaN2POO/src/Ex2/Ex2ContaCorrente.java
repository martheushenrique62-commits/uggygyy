package Ex2;
public class Ex2ContaCorrente implements Ex2Conta {

    private double saldo;
    private final double TAXA = 0.20;

    public Ex2ContaCorrente(double saldoInicial) {
        this.saldo = saldoInicial;
    }

    @Override
    public double getSaldo() {
        return saldo;
    }

    @Override
    public void sacar(double valor) {
        if (valor > 0) {
            double valorComTaxa = valor + (valor * TAXA);

            if (valorComTaxa <= saldo) {
                saldo -= valorComTaxa;
            } else {
                System.out.println("Saldo insuficiente!");
            }
        }

        else {
            System.out.println("Valor inválido para saque!");
        }
    }

    @Override
    public void depositar(double valor) {
        if (valor > 0) {
            double valorComTaxa = valor - (valor * TAXA);
            saldo += valorComTaxa;
        } else {
            System.out.println("Valor inválido para depósito!");
        }
    }

    @Override
    public String toString() {
        return "ContaCorrente{saldo=" + saldo + "}";
    }
}