package observer;

import model.AssentoEvent;

public interface AssentoListener {
	void assentoAtualizado(AssentoEvent event);
}
