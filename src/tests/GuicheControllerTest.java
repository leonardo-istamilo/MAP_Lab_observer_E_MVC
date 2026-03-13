package tests;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import controller.GuicheController;
import model.Onibus;
import model.StatusAssento;

class GuicheControllerTest {

    private Onibus onibus;
    private GuicheController controller;

    @BeforeEach
    public void setUp() {

        onibus = new Onibus(10);
        controller = new GuicheController(onibus);
    }

    @Test
    public void testeReservaViaController() {

        controller.reservar(3);

        assertEquals(
                StatusAssento.RESERVADO,
                onibus.getAssentos().get(2).getStatus());
    }

    @Test
    public void testeCompraViaController() {

        controller.comprar(6);

        assertEquals(
                StatusAssento.INDISPONIVEL,
                onibus.getAssentos().get(5).getStatus());
    }

}
