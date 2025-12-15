package model;

public class Vaga {
    private final int numero;
    private final TipoVaga tipo;
    private Veiculo veiculo;
    private Cliente cliente;

    public Vaga(int numero, TipoVaga tipo) {
        this.numero = numero;
        this.tipo = tipo;
    }

    public int getNumero() {
        return numero;
    }

    public TipoVaga getTipo() {
        return tipo;
    }

    public boolean isOcupada() {
        return veiculo != null;
    }

    public void ocupar(Veiculo veiculo, Cliente cliente) throws Exception {
        if (isOcupada())
            throw new Exception("Vaga já ocupada.");

        this.veiculo = veiculo;
        this.cliente = cliente;
    }

    public void liberar() {
        this.veiculo = null;
        this.cliente = null;
    }

    public Veiculo getVeiculo() {
        return veiculo;
    }

    public Cliente getCliente() {
        return cliente;
    }
}
