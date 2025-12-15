package model;

public class Ticket {
    private final Veiculo veiculo;
    private final long horas;

    public Ticket(Veiculo veiculo, long horas) {
        this.veiculo = veiculo;
        this.horas = horas;
    }

    public double getValor() {
        return veiculo.calcularValor(horas);
    }

    public Veiculo getVeiculo() {
        return veiculo;
    }

    public long getHoras() {
        return horas;
    }
}
