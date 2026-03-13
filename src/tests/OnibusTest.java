package tests;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import model.Onibus;
import model.StatusAssento;

class OnibusTest {

    private Onibus onibus;

    @BeforeEach
    public void setUp() {
        onibus = new Onibus(10);
    }

    @Test
    public void testeCriacaoOnibus() {

        assertEquals(10, onibus.getAssentos().size());
    }

    @Test
    public void testeReservarAssento() {

        onibus.reservarAssento(3);

        assertEquals(
                StatusAssento.RESERVADO,
                onibus.getAssentos().get(2).getStatus());
    }

    @Test
    public void testeComprarAssento() {

        onibus.comprarAssento(5);

        assertEquals(
                StatusAssento.INDISPONIVEL,
                onibus.getAssentos().get(4).getStatus());
    }

    @Test
    public void testeLiberarAssento() {

        onibus.reservarAssento(4);
        onibus.liberarAssento(4);

        assertEquals(
                StatusAssento.DISPONIVEL,
                onibus.getAssentos().get(3).getStatus());
    }

}
