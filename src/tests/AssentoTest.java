package tests;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import model.Assento;
import model.StatusAssento;

class AssentoTest {
	
    private Assento assento;

    @BeforeEach
    public void setUp() {
        assento = new Assento(1);
    }

    @Test
    public void testeCriacaoAssento() {

        assertEquals(1, assento.getNumero());
        assertEquals(StatusAssento.DISPONIVEL, assento.getStatus());
    }

    @Test
    public void testeMudancaStatus() {

        assento.setStatus(StatusAssento.RESERVADO);

        assertEquals(StatusAssento.RESERVADO, assento.getStatus());
    }
}
