package model;

public class Mensagem {
    private String textoBruto;
    private int pontuacaoRisco;

    public Mensagem(String textoBruto) {
        this.textoBruto = textoBruto;
        this.pontuacaoRisco = 0;
    }

    public String getTextoBruto() {
        return textoBruto;
    }

    public int getPontuacaoRisco() {
        return pontuacaoRisco;
    }

    public void setPontuacaoRisco(int pontuacaoRisco) {
        this.pontuacaoRisco = pontuacaoRisco;
    }
}
