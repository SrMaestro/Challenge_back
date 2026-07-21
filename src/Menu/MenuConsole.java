package Menu;

import model.Mensagem;
import service.AntiPhishService;
import java.util.Scanner;

public class MenuConsole {

    private final Scanner scanner;
    private final AntiPhishService antiPhishService;

    public MenuConsole() {
        this.scanner = new Scanner(System.in);
        this.antiPhishService = new AntiPhishService();
    }

    public void exibirMenuPrincipal() {
        int opcao = -1;

        while (opcao != 0) {
            System.out.println("\n==========================================");
            System.out.println("     SISTEMA DE SEGURANÇA ANTIPHISH");
            System.out.println("==========================================");
            System.out.println("1. Analisar Mensagem Suspeita");
            System.out.println("2. Sobre a Regra de Negócio");
            System.out.println("0. Sair");
            System.out.print("Escolha uma opção: ");

            try {
                opcao = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("\n[X] Opção inválida! Digite apenas números.");
                continue;
            }

            switch (opcao) {
                case 1 -> executarAnalise();
                case 2 -> exibirSobre();
                case 0 -> System.out.println("\nEncerrando o sistema. Até logo!");
                default -> System.out.println("\n[X] Opção inválida!");
            }
        }
    }

    private void executarAnalise() {
        System.out.println("\n--- NOVA ANÁLISE DE SEGURANÇA ---");
        System.out.println("Digite ou cole o texto da mensagem:");
        System.out.print("> ");
        String entrada = scanner.nextLine();

        if (entrada.trim().isEmpty()) {
            System.out.println("[X] A mensagem não pode estar vazia.");
            return;
        }

        Mensagem mensagem = new Mensagem(entrada);
        antiPhishService.analisarMensagem(mensagem);

        System.out.println("\n------------------------------------------");
        System.out.println("Pontuação Calculada: " + mensagem.getPontuacaoRisco());
        System.out.println("Resultado: " + antiPhishService.classificarRisco(mensagem.getPontuacaoRisco()));
        System.out.println("------------------------------------------");
    }

    private void exibirSobre() {
        System.out.println("\n--- SOBRE A REGRA DE NEGÓCIO ---");
        System.out.println("O AntiPhish utiliza um dicionário otimizado para identificar");
        System.out.println("palavras e engenharia social usadas em fraudes (ex: PIX, Urgente).");
        System.out.println("Normalizamos termos trocados (ex: P1X -> PIX) para evitar evasões.");
    }
}