import model.Onibus;
import view.PainelCentralView;
import view.QuiosqueView;
import controller.GuicheController;

public class Main {

    public static void main(String[] args) {

        Onibus onibus = new Onibus(10);

        PainelCentralView painel = new PainelCentralView(onibus);
        QuiosqueView quiosque = new QuiosqueView(onibus);

        onibus.adicionarListener(painel);
        onibus.adicionarListener(quiosque);

        GuicheController guiche = new GuicheController(onibus);

        painel.mostrarPainel();
        quiosque.mostrarLista();

        guiche.reservar(3);
        guiche.comprar(5);
        guiche.comprar(3);
    }
}
