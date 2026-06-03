package entities.classes.hotel;

import java.time.LocalDate;

public class Hospede {
    private String cidade;
    private LocalDate checkIn;
    private LocalDate checkOut;
    private int quantidadeHospedes;
    private int numeroQuarto;

    public Hospede(String cidade, LocalDate checkIn, LocalDate checkOut, int quantidadeHospedes, int numeroQuarto) {
        this.cidade= cidade;
        this.checkIn= checkIn;
        this.checkOut= checkOut;
        this.quantidadeHospedes= quantidadeHospedes;
        this.numeroQuarto= numeroQuarto;
    }

    public String getCidade() {
        return cidade;
    }

    public LocalDate getCheckIn() {
        return checkIn;
    }

    public LocalDate getCheckOut() {
        return checkOut;
    }

    public int getQuantidadeHospedes() {
        return quantidadeHospedes;
    }

    public int getNumeroQuarto() {
        return numeroQuarto;
    }

    @Override
    public String toString() {
        return
                "Cidade: " + cidade +
                "\nCheckIn: " + checkIn +
                "\nCheckOut: " + checkOut +
                "\nQuantidade de Hospedes: " + quantidadeHospedes;
    }
}
