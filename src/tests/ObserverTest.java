package tests;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import model.Onibus;

class ObserverTest {

    private Onibus onibus;
    private ListenerTeste listener;

    @BeforeEach
    public void setUp() {

        onibus = new Onibus(10);
        listener = new ListenerTeste();

        onibus.adicionarListener(listener);
    }

    @Test
    public void testeNotificacaoObserver() {

        onibus.reservarAssento(2);

        assertTrue(listener.notificado);
    }

}
