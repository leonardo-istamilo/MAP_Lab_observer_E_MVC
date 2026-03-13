package model;

import java.util.ArrayList;
import observer.AssentoListener;

public class Onibus {

    private ArrayList<Assento> assentos;
    private ArrayList<AssentoListener> listeners;

    public Onibus(int quantidade) {

        assentos = new ArrayList<>();
        listeners = new ArrayList<>();

        for (int i = 1; i <= quantidade; i++) {
            assentos.add(new Assento(i));
        }
    }

    public void adicionarListener(AssentoListener listener) {
        listeners.add(listener);
    }

    public void removerListener(AssentoListener listener) {
        listeners.remove(listener);
    }

    private void notificarListeners(AssentoEvent event) {
        for (AssentoListener i : listeners) {
            i.assentoAtualizado(event);
        }
    }

    public void reservarAssento(int numero) {

        Assento a = assentos.get(numero - 1);

        if (a.getStatus() == StatusAssento.DISPONIVEL) {

            a.setStatus(StatusAssento.RESERVADO);

            AssentoEvent event = new AssentoEvent(numero, StatusAssento.RESERVADO);

            notificarListeners(event);
        }
    }

    public void comprarAssento(int numero) {

        Assento a = assentos.get(numero - 1);

        if (a.getStatus() != StatusAssento.INDISPONIVEL) {

            a.setStatus(StatusAssento.INDISPONIVEL);

            AssentoEvent event = new AssentoEvent(numero, StatusAssento.INDISPONIVEL);

            notificarListeners(event);
        }
    }
    
    public void liberarAssento(int numero) {

        Assento a = assentos.get(numero - 1);

        if (a.getStatus() == StatusAssento.RESERVADO) {

            a.setStatus(StatusAssento.DISPONIVEL);

            AssentoEvent event = new AssentoEvent(numero, StatusAssento.DISPONIVEL);

            notificarListeners(event);
            
        } else if (a.getStatus() != StatusAssento.RESERVADO) {
        
        	System.out.println("O assento " + numero + " não está reservado.");
        }
    }

    public ArrayList<Assento> getAssentos() {
        return assentos;
    }

}