package app;

import java.util.Scanner;

import model.*;
import service.Estacionamento;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Estacionamento estacionamento = new Estacionamento(3, 2);
        boolean executando = true;

        while (executando) {
            try {
                System.out.println("\n=== SISTEMA DE ESTACIONAMENTO ===");
                System.out.println("1 - Entrada de Carro");
                System.out.println("2 - Entrada de Moto");
                System.out.println("3 - Listar todas as vagas");
                System.out.println("4 - Listar vagas livres");
                System.out.println("5 - Saída de veículo");
                System.out.println("0 - Sair");
                System.out.print("Opção: ");

                int opcao = sc.nextInt();
                sc.nextLine();

                switch (opcao) {

                    case 1 -> {
                        if (!estacionamento.temVagaDisponivelPara(TipoVaga.CARRO)) {
                            System.out.println("Não há vagas disponíveis para CARRO.");
                        } else {
                            registrarEntrada(sc, estacionamento, true);
                        }
                    }

                    case 2 -> {
                        if (!estacionamento.temVagaDisponivelPara(TipoVaga.MOTO)) {
                            System.out.println("Não há vagas disponíveis para MOTO.");
                        } else {
                            registrarEntrada(sc, estacionamento, false);
                        }
                    }

                    case 3 -> estacionamento.listarVagas();

                    case 4 -> estacionamento.listarVagas(true);

                    case 5 -> registrarSaida(sc, estacionamento);

                    case 0 -> executando = false;

                    default -> System.out.println("Opção inválida.");
                }

            } catch (Exception e) {
                System.out.println("Erro: " + e.getMessage());
            }
        }

        sc.close();
        System.out.println("Sistema encerrado.");
    }

    private static void registrarEntrada(
            Scanner sc,
            Estacionamento estacionamento,
            boolean carro) throws Exception {

        System.out.print("Nome do cliente: ");
        String nome = sc.nextLine();
        Cliente cliente = new Cliente(nome);

        System.out.print("Placa do veículo: ");
        String placa = sc.nextLine();

        Veiculo veiculo = carro ? new Carro(placa) : new Moto(placa);

        Vaga vaga = estacionamento.ocuparVaga(veiculo, cliente);

        System.out.print("Horas previstas: ");
        long horas = sc.nextLong();
        sc.nextLine();

        Ticket ticket = new Ticket(veiculo, horas);

        System.out.println("Veículo estacionado na vaga " + vaga.getNumero());
        System.out.println("Valor estimado: R$ " + ticket.getValor());
    }

    private static void registrarSaida(
            Scanner sc,
            Estacionamento estacionamento) throws Exception {

        System.out.print("Número da vaga: ");
        int numero = sc.nextInt();

        System.out.print("Horas utilizadas: ");
        long horas = sc.nextLong();
        sc.nextLine();

        Ticket ticket = estacionamento.liberarVaga(numero, horas);

        System.out.println("Saída realizada com sucesso!");
        System.out.println("Placa: " + ticket.getVeiculo().getPlaca());
        System.out.println("Valor final: R$ " + ticket.getValor());
    }
}
