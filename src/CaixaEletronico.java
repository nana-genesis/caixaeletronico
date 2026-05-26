/**
 * Classe que representa um Caixa Eletrônico do mundo real.
 * Contém propriedades e comportamentos básicos de um terminal bancário.
 *
 * @author Natalia
 * @version 1.0
 */
public class CaixaEletronico {
    // Atributos privados (como no Carro)
    private double saldo;
    private double limite;
    private String numeroConta;
    private String banco;

    // Construtor (como no Carro)
    public CaixaEletronico(String numeroConta, String banco, double saldoInicial, double limiteInicial) {
        this.numeroConta = numeroConta;
        this.banco = banco;
        this.saldo = saldoInicial;
        this.limite = limiteInicial;
    }

    // Método para consultar saldo
    public void consultarSaldo() {
        System.out.println("Saldo atual: R$ " + String.format("%.2f", saldo));
    }

    // Método para depositar
    public void depositar(double valor) {
        if (valor > 0) {
            saldo += valor;
            System.out.println("Depósito de R$ " + valor + " realizado.");
        } else {
            System.out.println("Valor inválido.");
        }
    }

    // Método para sacar
    public void sacar(double valor) {
        double disponivel = saldo + limite;
        if (valor > 0 && valor <= disponivel) {
            saldo -= valor;
            System.out.println("Saque de R$ " + valor + " efetuado.");
        } else {
            System.out.println("Saldo insuficiente.");
        }
    }

    // Método para exibir informações (igual mostrarModelo() do colega)
    public void exibirInformacoes() {
        System.out.println("Banco: " + banco + " | Conta: " + numeroConta);
        System.out.println("Saldo: R$ " + saldo + " | Limite: R$ " + limite);
    }

    // Método main para teste (igual ao colega)
    public static void main(String[] args) {
        CaixaEletronico meuCaixa = new CaixaEletronico("12345-6", "Banco do Brasil", 500.00, 200.00);
        meuCaixa.exibirInformacoes();
        meuCaixa.depositar(100);
        meuCaixa.sacar(50);
        meuCaixa.consultarSaldo();
    }
}