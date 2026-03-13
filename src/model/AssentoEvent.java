package model;

public class AssentoEvent {
    private int numeroAssento;
    private StatusAssento status;

    public AssentoEvent(int numeroAssento, StatusAssento status) {
        this.numeroAssento = numeroAssento;
        this.status = status;
    }

    public int getNumeroAssento() {
        return numeroAssento;
    }

    public StatusAssento getStatus() {
        return status;
    }
}
