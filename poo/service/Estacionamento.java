package service;

import java.util.ArrayList;
import java.util.List;

import model.*;

public class Estacionamento {

    private List<Vaga> vagas = new ArrayList<>();

    public Estacionamento(int vagasCarro, int vagasMoto) {
        int numero = 1;

        for (int i = 0; i < vagasCarro; i++) {
            vagas.add(new Vaga(numero++, TipoVaga.CARRO));
        }

        for (int i = 0; i < vagasMoto; i++) {
            vagas.add(new Vaga(numero++, TipoVaga.MOTO));
        }
    }

    public boolean temVagaDisponivelPara(TipoVaga tipo) {
        for (Vaga v : vagas) {
            if (!v.isOcupada() && v.getTipo() == tipo) {
                return true;
            }
        }
        return false;
    }

    public Vaga ocuparVaga(Veiculo veiculo, Cliente cliente) throws Exception {
        TipoVaga tipoNecessario =
                (veiculo instanceof Carro) ? TipoVaga.CARRO : TipoVaga.MOTO;

        for (Vaga v : vagas) {
            if (!v.isOcupada() && v.getTipo() == tipoNecessario) {
                v.ocupar(veiculo, cliente);
                return v;
            }
        }

        throw new Exception("Não há vagas disponíveis para este tipo de veículo.");
    }

    public Ticket liberarVaga(int numeroVaga, long horas) throws Exception {
        for (Vaga v : vagas) {
            if (v.getNumero() == numeroVaga) {

                if (!v.isOcupada())
                    throw new Exception("Esta vaga já está livre.");

                Veiculo veiculo = v.getVeiculo();
                Ticket ticket = new Ticket(veiculo, horas);

                v.liberar();
                return ticket;
            }
        }

        throw new Exception("Vaga não encontrada.");
    }

    public void listarVagas() {
        for (Vaga v : vagas) {
            if (v.isOcupada()) {
                System.out.println(
                    "Vaga " + v.getNumero() +
                    " (" + v.getTipo() + ") - OCUPADA | " +
                    "Cliente: " + v.getCliente().getNome() +
                    " | Placa: " + v.getVeiculo().getPlaca()
                );
            } else {
                System.out.println(
                    "Vaga " + v.getNumero() +
                    " (" + v.getTipo() + ") - LIVRE"
                );
            }
        }
    }

    public void listarVagas(boolean apenasLivres) {
        for (Vaga v : vagas) {
            if (!apenasLivres || !v.isOcupada()) {
                System.out.println(
                    "Vaga " + v.getNumero() +
                    " (" + v.getTipo() + ")"
                );
            }
        }
    }
}
