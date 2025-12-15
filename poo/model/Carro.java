package model;

public class Carro extends Veiculo {

    public Carro(String placa) {
        super(placa);
    }

    @Override
    public double calcularValor(long horas) {
        return horas * 5.0;
    }
}
