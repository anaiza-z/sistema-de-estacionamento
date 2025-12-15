package model;

public class Moto extends Veiculo {

    public Moto(String placa) {
        super(placa);
    }

    @Override
    public double calcularValor(long horas) {
        return horas * 3.0;
    }
}
