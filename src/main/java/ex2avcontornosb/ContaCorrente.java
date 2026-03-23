package ex2avcontornosb;

public class ContaCorrente extends ContaBancaria {

    private double limiteDescuberto;

    public ContaCorrente(String titular, double saldoInicial, double limiteDescuberto) {
        super(titular, saldoInicial);
        this.limiteDescuberto = limiteDescuberto;
    }

    @Override
    public void retirar(double cantidade) {
        if (saldo - cantidade >= 0) {
            saldo -= cantidade;
        }
    }
}