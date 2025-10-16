import models.Payment;
import models.PaymentResponse;
import services.PaymentSystem;
import enums.PaymentType;
import enums.PaymentStatus;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        PaymentSystem system = new PaymentSystem();
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== SISTEMA DE PAGAMENTOS ===");
        System.out.println("Bem-vindo ao Sistema de Processamento de Pagamentos!\n");

        boolean continuar = true;

        while (continuar) {
            System.out.println("=== NOVO PAGAMENTO ===");

            // Gerar ID automático
            String paymentId = "PAY" + System.currentTimeMillis();

            // Entrada do valor
            double amount = 0;
            boolean valorValido = false;
            while (!valorValido) {
                System.out.print("Digite o valor do pagamento: R$");
                try {
                    amount = Double.parseDouble(scanner.nextLine());
                    if (amount > 0) {
                        valorValido = true;
                    } else {
                        System.out.println("Erro: O valor deve ser positivo!\n");
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Erro: Por favor, digite um número válido!\n");
                }
            }

            // Seleção do tipo de pagamento
            PaymentType paymentType = selecionarTipoPagamento(scanner);

            // Entrada do nome do cliente
            String customer = "";
            while (customer.isBlank()) {
                System.out.print("Digite o nome do cliente: ");
                customer = scanner.nextLine().trim();
                if (customer.isBlank()) {
                    System.out.println("Erro: O nome do cliente não pode estar vazio!\n");
                }
            }

            // Criar e processar pagamento
            try {
                Payment payment = new Payment(
                        paymentId,
                        amount,
                        paymentType,
                        PaymentStatus.PENDING,
                        customer
                );

                System.out.println("\n=== PROCESSANDO PAGAMENTO ===");
                PaymentResponse response = system.executePayment(payment);

                // Exibir resultados
                System.out.println(response.payment().formatSummary());
                System.out.println("Resultado: " + response.message());

                if (response.success()) {
                    System.out.println("✅ PAGAMENTO APROVADO!");
                } else {
                    System.out.println("❌ PAGAMENTO RECUSADO!");
                }

            } catch (IllegalArgumentException e) {
                System.out.println("Erro ao criar pagamento: " + e.getMessage());
            }

            // Perguntar se deseja continuar
            System.out.print("\nDeseja processar outro pagamento? (s/n): ");
            String resposta = scanner.nextLine().trim().toLowerCase();
            continuar = resposta.equals("s") || resposta.equals("sim") || resposta.equals("y") || resposta.equals("yes");
            System.out.println();
        }

        // Exibir resumo dos tipos de pagamento
        exibirTiposPagamento();

        System.out.println("Obrigado por usar o Sistema de Pagamentos! 👋");
        scanner.close();
    }

    private static PaymentType selecionarTipoPagamento(Scanner scanner) {
        System.out.println("\nMétodos de pagamento disponíveis:");
        PaymentType[] tipos = PaymentType.values();

        for (int i = 0; i < tipos.length; i++) {
            System.out.printf("%d. %s (Taxa: %.2f%%)%n",
                    i + 1,
                    tipos[i].getDescription(),
                    tipos[i].getFeePercentage()
            );
        }

        PaymentType tipoSelecionado = null;
        while (tipoSelecionado == null) {
            System.out.print("Selecione o método de pagamento (1-" + tipos.length + "): ");
            try {
                int escolha = Integer.parseInt(scanner.nextLine());
                if (escolha >= 1 && escolha <= tipos.length) {
                    tipoSelecionado = tipos[escolha - 1];
                    System.out.println("Selecionado: " + tipoSelecionado.getDescription());
                } else {
                    System.out.println("Erro: Por favor, selecione uma opção válida!\n");
                }
            } catch (NumberFormatException e) {
                System.out.println("Erro: Por favor, digite um número válido!\n");
            }
        }

        return tipoSelecionado;
    }

    private static void exibirTiposPagamento() {
        System.out.println("\n=== RESUMO DOS TIPOS DE PAGAMENTO ===");
        for (PaymentType type : PaymentType.values()) {
            System.out.printf("• %s - Taxa: %.2f%%%n",
                    type.getDescription(),
                    type.getFeePercentage()
            );
        }
    }
}