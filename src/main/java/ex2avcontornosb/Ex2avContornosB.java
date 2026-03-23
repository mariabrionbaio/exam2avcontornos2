package ex2avcontornosb;

public class Ex2avContornosB {

    public static void main(String[] args) {

        ContaBancaria conta1 = new ContaBancaria("Ana", 100);
        ContaAforro conta2 = new ContaAforro("Luis", 200, 5);
        ContaCorrente conta3 = new ContaCorrente("Marta", 50, 100);

        conta1.ingresar(50);
        conta1.retirar(200); // debería dar erro ou controlarse

        conta2.aplicarIntereses();

        conta3.retirar(120); // debería permitir ata límite

        System.out.println("Saldo conta1: " + conta1.getSaldo());
        System.out.println("Saldo conta2: " + conta2.getSaldo());
        System.out.println("Saldo conta3: " + conta3.getSaldo());
    }
}
