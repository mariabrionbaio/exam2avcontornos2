package ex2avcontornosb;

public class ContaBancaria {

    protected String titular;
    protected double saldo;

    public ContaBancaria(String titular, double saldoInicial) {
        this.titular = titular;
        this.saldo = saldoInicial;
    }

    public void ingresar(double cantidade) {
        saldo += cantidade;
        System.out.println("Se ha ingresado la cantidad");
    }

    public void retirar(double cantidade) {
        saldo -= cantidade;
        System.out.println("Se ha retirado la cantidad");
    }

    public double getSaldo() {
        return saldo;
    }

    public String getTitular() {
        return titular;
    }
}