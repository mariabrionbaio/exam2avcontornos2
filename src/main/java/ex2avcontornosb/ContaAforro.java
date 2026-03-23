package ex2avcontornosb;

public class ContaAforro extends ContaBancaria {

    private double interes;

    public ContaAforro(String titular, double saldoInicial, double interes) {
        super(titular, saldoInicial);
        this.interes = interes;
    }

    public void aplicarIntereses() {
   
        saldo += saldo * interes / 1000;
    }
}