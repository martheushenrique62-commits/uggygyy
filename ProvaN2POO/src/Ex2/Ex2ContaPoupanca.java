package Ex2;
public class Ex2ContaPoupanca implements Ex2Conta {

    private double saldo;

    public Ex2ContaPoupanca(double saldoInicial) {
        this.saldo = saldoInicial;
    }

    @Override
    public double getSaldo() {
        return saldo;
    }

    @Override
    public void sacar(double valor) {
        if (valor <= saldo && valor > 0) {
            saldo -= valor;
        } else {
            System.out.println("Saque inválido ou saldo insuficiente!");
        }
    }

    @Override
    public void depositar(double valor) {
        if (valor > 0) {
            saldo += valor;
        } else {
            System.out.println("Depósito inválido!");
        }
    }

    @Override
    public String toString() {
        return "ContaPoupanca{saldo=" + saldo + "}";
    }
}
