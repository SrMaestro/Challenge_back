import java.util.Scanner;

public class DetectorGolpe {

    String[] palavrasSuspeitas = {
            "pix",
            "você ganhou",
            "cartao",
            "celular",
            "gratuito",
            "senha",
            "email",
            "dinheiro",

    };

    public void verificarMensagem() {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite a mensagem suspeita: ");
        String mensagem = scanner.nextLine().toLowerCase();

        boolean suspeita = false;

        for (String palavra : palavrasSuspeitas) {
            if (mensagem.contains(palavra)) {
                System.out.println("Palavra suspeita encontrada: " + palavra);
                suspeita = true;
            }
        } if (suspeita) {
            System.out.println("⚠ A mensagem pode ser um golpe.");
        } else {
            System.out.println("✅ Nenhuma palavra suspeita encontrada.");
        }
    }
}
