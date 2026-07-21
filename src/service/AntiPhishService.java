package service;

import model.Mensagem;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class AntiPhishService {

    private final Set<String> dicionarioSuspeito;

    public AntiPhishService() {
        // Inicializa o dicionário em memória com buscas em tempo O(1)
        this.dicionarioSuspeito = new HashSet<>(Arrays.asList(
                "pix", "urgente", "bloqueado", "bloqueada", "cancelado",
                "link", "http", "https", "ganhou", "premio", "parabens", "recadastramento"
        ));
    }

    public void analisarMensagem(Mensagem mensagem) {
        String textoTratado = normalizarTexto(mensagem.getTextoBruto());
        String[] palavras = textoTratado.split("\\s+");

        int pontuacao = 0;
        for (String palavra : palavras) {
            if (dicionarioSuspeito.contains(palavra)) {
                pontuacao += 2;
            }
        }

        mensagem.setPontuacaoRisco(pontuacao);
    }

    public String classificarRisco(int pontuacao) {
        if (pontuacao >= 4) {
            return "[!] ALTO RISCO DE GOLPE";
        } else if (pontuacao >= 2) {
            return "[?] MENSAGEM SUSPEITA";
        } else {
            return "[V] MENSAGEM APARENTEMENTE SEGURA";
        }
    }

    private String normalizarTexto(String texto) {
        return texto.toLowerCase()
                .replace("1", "i")
                .replace("0", "o")
                .replace("3", "e")
                .replaceAll("[^a-z\\s]", "");
    }
}