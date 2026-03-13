package view;

import observer.AssentoListener;
import model.Assento;
import model.AssentoEvent;
import model.Onibus;
import model.StatusAssento;

public class PainelCentralView implements AssentoListener {

    private Onibus onibus;

    public PainelCentralView(Onibus onibus) {
        this.onibus = onibus;
    }

    public void mostrarPainel() {

        System.out.println("\nPAINEL CENTRAL:");

        for (Assento a : onibus.getAssentos()) {

            if (a.getStatus() == StatusAssento.DISPONIVEL) {
            	System.out.print("[Vd] "); //verde
            	
            } else if (a.getStatus() == StatusAssento.RESERVADO) {
            	System.out.print("[Am] "); //amarelo
            	
            } else {
            	System.out.print("[Vr] "); //vermelho
            }
                
        }
        System.out.println();
    }

    @Override
    public void assentoAtualizado(AssentoEvent event) {

        System.out.println("\nPainel atualizado: Assento "
                + event.getNumeroAssento()
                + " agora está "
                + event.getStatus());

        mostrarPainel();
    }
}