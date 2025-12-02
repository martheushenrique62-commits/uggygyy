package Ex2;
public class Ex2TesteConta {
    public static void main(String[] args) {

        Ex2Conta cp = new Ex2ContaPoupanca(1000);
        Ex2Conta cc = new Ex2ContaCorrente(1000);

        cp.depositar(200);
        cp.sacar(100);

        cc.depositar(200);
        cc.sacar(100);

        System.out.println("\nSaldo Poupança: " + cp.getSaldo());
        System.out.println("Saldo Corrente: " + cc.getSaldo());
    }
}