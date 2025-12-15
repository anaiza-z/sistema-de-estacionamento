package model;

import contract.Cobravel;

public abstract class Veiculo implements Cobravel {
    private String placa;

    public Veiculo(String placa) {
        this.placa = placa;
    }

    public String getPlaca() {
        return placa;
    }
}
