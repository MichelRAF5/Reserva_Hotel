package entities.classes.hotel;

import java.time.LocalDate;

public class Reserva {
    // Dados de todos os quartos dos hoteis
    private Quarto[] quartosHotel = {
            // Rio de Janeiro
            new Quarto("Rio de Janeiro", 1, true),
            new Quarto("Rio de Janeiro", 2, false),
            new Quarto("Rio de Janeiro", 3, false),
            new Quarto("Rio de Janeiro", 4, true),
            // São Paulo
            new Quarto("São Paulo", 1, true),
            new Quarto("São Paulo", 2, true),
            new Quarto("São Paulo", 3, false),
            new Quarto("São Paulo", 4, false),
            // Salvador
            new Quarto("Salvador", 1, false),
            new Quarto("Salvador", 2, true),
            new Quarto("Salvador", 3, false),
            new Quarto("Salvador", 4, true),
            // Gramado
            new Quarto("Gramado", 1, true),
            new Quarto("Gramado", 2, false),
            new Quarto("Gramado", 3, true),
            new Quarto("Gramado", 4, true)
    };

    // Exibe os quartos disponiveis na cidade solicitada
    public String exibirQuartos(String cidade) {
        String quartosDisponiveis = "";

        for (Quarto quarto : quartosHotel) {
            if (quarto.getCidade().equalsIgnoreCase(cidade) && quarto.getDisponibilidade()) {
                quartosDisponiveis+= "Quarto " + quarto.getNumeroQuarto() + "\n";
            }
        }

        if (quartosDisponiveis.equals("")) {
            quartosDisponiveis+= "Não há quartos disponíveis nessa cidade.";
        }

        return quartosDisponiveis;
    }

    // Converte ano, mes e dia de int para LocalDate
    public LocalDate converterHorario(int ano, int mes, int dia) {
        return LocalDate.of(ano, mes, dia);
    }

    // Realiza a reserva e retorna true(reserva realizada) ou false(falha na reserva)
    public boolean realizarReserva(Hospede hospede) {
        boolean reservaRealizada = false;

        for (Quarto quarto : quartosHotel) {
            if (hospede.getCidade().equalsIgnoreCase(quarto.getCidade()) && hospede.getNumeroQuarto() == quarto.getNumeroQuarto() && quarto.getDisponibilidade()) {
                reservaRealizada = true;
                quarto.setDisponibilidade(false);
                break;
            }
        }

        return reservaRealizada;
    }
}
