package entities.classes.pagamento;

public class Cartao {
    private String numCartao;

    public Cartao(String numCartao) {
        this.numCartao= numCartao;
    }

    public boolean verificarCartao() {
        if (numCartao.length() == 16) {
            return true;
        }
        else
            return false;
    }
}
