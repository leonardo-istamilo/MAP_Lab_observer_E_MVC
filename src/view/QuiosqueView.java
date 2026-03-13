package view;

import observer.AssentoListener;
import model.Assento;
import model.AssentoEvent;
import model.Onibus;

public class QuiosqueView implements AssentoListener {

    private Onibus onibus;

    public QuiosqueView(Onibus onibus) {
        this.onibus = onibus;
    }

    public void mostrarLista() {

        System.out.println("\nQUIOSQUE:");

        for (Assento a : onibus.getAssentos()) {

            System.out.println("Assento "
                    + a.getNumero()
                    + " - "
                    + a.getStatus());
        }
    }

    @Override
    public void assentoAtualizado(AssentoEvent event) {

        System.out.println("\nQuiosque atualizado!");

        mostrarLista();
    }
}