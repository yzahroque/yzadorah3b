public class ContaBancaria {
    // Atributos da classe
    public String nomeCliente;
    public String cpf;
    public String nomeBanco;
    public int agencia;
    public int numeroConta;
    public double saldo = 500.00; // Saldo inicial obrigatório

    // Método para sacar que atualiza o saldo e retorna o valor sacado
    public double sacar(double valor) {
        if (valor > 0 && valor <= saldo) {
            saldo -= valor; // Atualiza o saldo subtraindo o valor
            System.out.println("Saque de R$ " + valor + " realizado com sucesso!");
        } else {
            System.out.println("Saldo insuficiente ou valor de saque inválido!");
        }
        return saldo;
    }
}