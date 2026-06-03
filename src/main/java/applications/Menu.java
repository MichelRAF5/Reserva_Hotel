package applications;

import entities.classes.hotel.Hospede;
import entities.classes.pagamento.Cartao;
import entities.classes.pagamento.Pagamento;
import entities.classes.hotel.Reserva;
import entities.classes.pagamento.Pix;
import entities.enums.Pagamentos;
import entities.enums.Reservas;
import entities.enums.RespostasMenu;

import javax.swing.plaf.synth.SynthOptionPaneUI;
import java.util.Scanner;

public class Menu {
    Scanner sc = new Scanner(System.in);
    Reserva reserva = new Reserva();
    Pagamento pagamento = new Pagamento();

    public void menuPrincipal() {
        char resp;

        do {
            System.out.println(
                    "==============================\n"+
                            "O que gostaria de fazer?\n"+
                            "1- Realizar reserva\n"+
                            "2- Sair\n"
            );
            resp= sc.next().charAt(0);
            System.out.println("==============================");
            sc.nextLine(); // Limpar buffer

            if (resp == '1') {
                System.out.println(RespostasMenu.ABRINDO_RESERVAS);
                menuReservas();
            }
            else if (resp == '2') {
                System.out.println(RespostasMenu.SAINDO);
            }
            else
                System.out.println(RespostasMenu.OPCAO_INVALIDA);

        } while (resp!='2');
    }

    // Lê os dados da reserva desejada e realiza as verificações
    public void menuReservas() {
        String cidadeDesejada;

        do {
            System.out.println(
                    "==============================\n" +
                            "Nossa rede possui hotéis em: São Paulo, Rio de Janeiro, Salvador e Gramado\n" +
                            "Digite qual cidade gostaria de verificar vagas:"
            );
            cidadeDesejada = sc.nextLine();

            if (!cidadeDesejada.equalsIgnoreCase("São Paulo") && !cidadeDesejada.equalsIgnoreCase("Rio de Janeiro") && !cidadeDesejada.equalsIgnoreCase("Salvador") && !cidadeDesejada.equalsIgnoreCase("Gramado")) {
                System.out.println(RespostasMenu.OPCAO_INVALIDA);
            }

        } while (!cidadeDesejada.equalsIgnoreCase("São Paulo") && !cidadeDesejada.equalsIgnoreCase("Rio de Janeiro") && !cidadeDesejada.equalsIgnoreCase("Salvador") && !cidadeDesejada.equalsIgnoreCase("Gramado"));

        System.out.println("Digite a data de Check In.");
        System.out.println("Ano:");
        int anoCheckIn = sc.nextInt();
        System.out.println("Mês");
        int mesCheckIn = sc.nextInt();
        System.out.println("Dia");
        int diaCheckIn = sc.nextInt();
        sc.nextLine(); // Limpar buffer

        System.out.println("Digite a data de Check Out.");
        System.out.println("Ano:");
        int anoCheckOut = sc.nextInt();
        System.out.println("Mês");
        int mesCheckOut = sc.nextInt();
        System.out.println("Dia");
        int diaCheckOut = sc.nextInt();
        sc.nextLine(); // Limpar buffer

        System.out.println("Digite a quantidade de hóspedes");
        int quantidadeHospedes = sc.nextInt();

        System.out.println("====================================");
        System.out.println(reserva.exibirQuartos(cidadeDesejada));
        System.out.println("Digite qual quarto gostaria de reservar");
        int quartoSolicitado = sc.nextInt();
        System.out.println("====================================");

        Hospede hospede= new Hospede(cidadeDesejada, reserva.converterHorario(anoCheckIn, mesCheckIn, diaCheckIn), reserva.converterHorario(anoCheckOut, mesCheckOut, diaCheckOut), quantidadeHospedes, quartoSolicitado);

        menuPagamento(hospede);
    }

    public void menuPagamento(Hospede hospede) {
        System.out.println("Reserva selecionada:");
        System.out.println(hospede.toString());
        System.out.println(
                "==============================\n" +
                        String.format("Valor para pagamento: R$%.2f%n", pagamento.valorFinal(hospede)) +
                        "Selecione a forma de pagamento:\n" +
                        "1- PIX\n" +
                        "2- Cartão"
        );
        char formaPagamento;

        do {
            formaPagamento = sc.next().charAt(0);

            if (formaPagamento == '1') {
                Pix pix = new Pix();

                System.out.println(
                        "==============================\n" +
                                "Você selecionou PIX como forma de pagamento.\n" +
                                pix.toString() + "\n" +
                                "Aperte ENTER para confirmar o pagamento."
                );
                sc.nextLine(); // Limpar buffer
                sc.nextLine(); // Esperar o usuário apertar ENTER
                System.out.println(Pagamentos.PIX_CONFIRMADO);

                if (reserva.realizarReserva(hospede)) {
                    System.out.println(Reservas.RESERVA_REALIZADA);
                }
                else
                    System.out.println(Reservas.ERRO_NA_RESERVA);

            }
            else if (formaPagamento == '2') {
                System.out.println(
                        "==============================\n" +
                                "Você selecionou Cartão como forma de pagamento.\n" +
                                "Digite o número do cartão:"
                );
                sc.nextLine(); // Limpar buffer
                Cartao cartao = new Cartao(sc.nextLine());

                if (cartao.verificarCartao()) {
                    System.out.println(Pagamentos.CARTAO_CONFIRMADO);
                    if (reserva.realizarReserva(hospede)) {
                        System.out.println(Reservas.RESERVA_REALIZADA);
                    }
                    else
                        System.out.println(Reservas.ERRO_NA_RESERVA);

                }
                else
                    System.out.println(Pagamentos.CARTAO_INVALIDO);
            }
            else
                System.out.println(RespostasMenu.OPCAO_INVALIDA);

        } while (formaPagamento!= '1' && formaPagamento != '2');
    }
}
