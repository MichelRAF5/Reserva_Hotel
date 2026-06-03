package entities.classes.hotel;

public class Quarto {
    private String cidade;
    private int numeroQuarto;
    private boolean disponibilidade;

    public Quarto(String cidade, int numeroQuarto, boolean disponibilidade) {
        this.cidade= cidade;
        this.numeroQuarto= numeroQuarto;
        this.disponibilidade= disponibilidade;
    }

    public boolean getDisponibilidade() {
        return disponibilidade;
    }

    public void setDisponibilidade(boolean disponibilidade) {
        this.disponibilidade = disponibilidade;
    }

    public int getNumeroQuarto() {
        return numeroQuarto;
    }

    public String getCidade() {
        return cidade;
    }
}
