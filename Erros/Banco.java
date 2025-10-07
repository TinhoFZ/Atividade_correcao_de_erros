// Sistema Bancário 

import java.util.*;

class Conta {
    private String titular;
    private double saldo;
    
    // Nunca são usados
    private double limite;
    private boolean ativa;

    public Conta(String titular, double saldo, double limite) {
        this.titular = titular;
        this.saldo = saldo;
        this.limite = limite;
        this.ativa = true;
    }

    public void sacar(double valor) {
        // O valor do saldo ainda era contado mesmo se fosse negativo
    	if (valor < 0) {
            System.out.println("Erro: valor negativo");
        } else {
        	saldo -= valor; 
        }
    }

    public void depositar(double valor) {
        saldo += valor;
    }

    // Nunca é usado
    public void desativar() {
        ativa = false;
    }

    public double calcularJuros(double taxa) {
        return saldo / taxa; 
    }

    // Nunca é usado
    public void exibirDados() {
        System.out.println("Titular: " + titular + " | Saldo: " + saldo);
    }
}

public class Banco {
    static List<Conta> contas = new ArrayList<>();

    public static void main(String[] args) {
        inicializarContas();
        menuPrincipal();
    }

    private static void inicializarContas() {
        contas.add(new Conta("Italo", 1000, 500));
        contas.add(new Conta("Maria", 2000, 1000));
        contas.add(new Conta("José", -200, 300)); 
        contas.add(new Conta("Ana", 500, 0)); 
    }

    private static void menuPrincipal() {
        Scanner sc = new Scanner(System.in);
        int opcao = 0;
        while (opcao != 5) {
            System.out.println("\n=== MENU ===");
            System.out.println("1 - Listar Contas");
            System.out.println("2 - Sacar");
            System.out.println("3 - Depositar");
            System.out.println("4 - Calcular Juros");
            System.out.println("5 - Sair");
            opcao = sc.nextInt();

            switch (opcao) {
                case 1:
                    listarContas();
                    break;
                case 2:
                    System.out.print("ID da conta: ");
                    int idSaque = sc.nextInt();
                    System.out.print("Valor: ");
                    double valorSaque = sc.nextDouble();
                    contas.get(idSaque).sacar(valorSaque); 
                    break;
                case 3:
                    System.out.print("ID da conta: ");
                    int idDep = sc.nextInt();
                    System.out.print("Valor: ");
                    double valorDep = sc.nextDouble();
                    contas.get(idDep).depositar(valorDep);
                    break;
                case 4:
                    for (Conta c : contas) {
                    	// Anteriormente o número 0 estava sendo enviado
                        System.out.println("Juros: " + c.calcularJuros(2)); 
                    }
                    break;
                case 5:
                    System.out.println("Saindo...");
                    break;
                default:
                    System.out.println("Opção inválida");
            }
        }
        sc.close();
    }

    private static void listarContas() {
        System.out.println("=== CONTAS CADASTRADAS ===");
        for (Conta conta : contas) {
        	// Anteriormente usava-se as variáveis públicas do objeto ao invés de chamar o método dedicado
        	conta.exibirDados();
        }
    }
}
