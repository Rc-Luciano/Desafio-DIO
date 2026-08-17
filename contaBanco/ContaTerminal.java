import java.util.Scanner;

public class ContaTerminal {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        int numeroConta;
        String agencia;
        String nomeCliente;
        double saldo;

        System.out.println("Por favor, digite o seu nome completo: ");
        nomeCliente = scan.nextLine().toUpperCase();
        System.out.println("Por favor, digite sua agência: ");
        agencia = scan.nextLine();
        System.out.println("Por favor, digite o número de sua conta: ");
        numeroConta = scan.nextInt();
        System.out.println("Por favor, digite o saldo na sua conta: ");
        saldo = scan.nextDouble();

        System.out.println("Olá " + nomeCliente + ", obrigado por criar uma conta em nosso banco, sua agência é " + agencia + ", conta " + numeroConta + " e seu saldo de R$" + saldo +" já está disponível para saque");
    }
}
