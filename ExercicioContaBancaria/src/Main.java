import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Instancia o Scanner para leitura de dados do teclado
        Scanner scanner = new Scanner(System.in);
        
        // Cria um novo objeto da classe ContaBancaria
        ContaBancaria conta = new ContaBancaria();

        System.out.println("--- CADASTRO DE CONTA BANCÁRIA ---");
        
        System.out.print("Digite o nome do cliente: ");
        conta.nomeCliente = scanner.nextLine();
        
        System.out.print("Digite o CPF: ");
        conta.cpf = scanner.nextLine();
        
        System.out.print("Digite o nome do banco: ");
        conta.nomeBanco = scanner.nextLine();
        
        System.out.print("Digite o número da agência: ");
        conta.agencia = scanner.nextInt();
        
        System.out.print("Digite o número da conta: ");
        conta.numeroConta = scanner.nextInt();

        // Mostra os dados cadastrados e o saldo inicial
        System.out.println("\n--- DADOS DA CONTA CADASTRADA ---");
        System.out.println("Cliente: " + conta.nomeCliente);
        System.out.println("CPF: " + conta.cpf);
        System.out.println("Banco: " + conta.nomeBanco);
        System.out.println("Agência: " + conta.agencia + " | Conta: " + conta.numeroConta);
        System.out.println("Saldo Inicial: R$ " + conta.saldo);

        // Solicita o valor do saque
        System.out.println("\n--- OPERAÇÃO DE SAQUE ---");
        System.out.print("Digite o valor que deseja sacar: ");
        double valorSaque = scanner.nextDouble();

        // Executa o método sacar
        conta.sacar(valorSaque);

        // Exibe o saldo final atualizado
        System.out.println("Saldo Atual: R$ " + conta.saldo);

        // Fecha o scanner
        scanner.close();
    }
}