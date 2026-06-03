package entities.classes.pagamento;

import entities.classes.hotel.Hospede;

import java.time.temporal.ChronoUnit;

public class Pagamento {
    private double valorDiaria= 100.00;

    // Calcula o valor total da reserva e aplica 10% de desconto caso a estadia seja maior que 5 dias
    public double valorFinal(Hospede hospede) {
        int diasReserva= (int) ChronoUnit.DAYS.between(hospede.getCheckIn(), hospede.getCheckOut()); // calcula quantos dias durará a reserva em int

        double valorTotal= diasReserva * valorDiaria;
        double desconto= 0;

        if (diasReserva > 5) {
            desconto= valorTotal * 0.1;
        }

        return valorTotal - desconto;
    }
}
