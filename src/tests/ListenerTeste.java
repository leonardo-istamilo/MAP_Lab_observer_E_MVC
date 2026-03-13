package tests;

import model.AssentoEvent;
import observer.AssentoListener;

public class ListenerTeste implements AssentoListener {

    public boolean notificado;

    @Override
    public void assentoAtualizado(AssentoEvent event) {
        notificado = true;
    }
}
