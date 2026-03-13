package controller;

import model.Onibus;

public class GuicheController {

    private Onibus onibus;

    public GuicheController(Onibus onibus) {
        this.onibus = onibus;
    }

    public void reservar(int numero) {

        System.out.println("\nReserva do assento " + numero);

        onibus.reservarAssento(numero);
    }

    public void comprar(int numero) {

        System.out.println("\nCompra do assento " + numero);

        onibus.comprarAssento(numero);
    }
    
    public void cancelarReserva(int numero) {

        System.out.println("\nCancelamento da reserva do assento " + numero);

        onibus.liberarAssento(numero);
    }
}