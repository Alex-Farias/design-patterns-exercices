package br.edu.sie.cyberpunk;

import br.edu.sie.mediator.ComponenteUI;
import br.edu.sie.mediator.MediatorLoja;

public class DeckNetrunner extends ComponenteUI {

    private boolean habilitado = false;

    public DeckNetrunner(MediatorLoja mediator) {
        super(mediator);
    }

    public void setHabilitado(boolean habilitado) {
        this.habilitado = habilitado;
        System.out.println("[Deck] Interface de hacking " + (habilitado ? "ativa." : "desativada."));
    }

    public void hackear() {
        if (habilitado) {
            System.out.println("[Deck] Intrusion iniciada... Firewall do Ripperdoc comprometido.");
            mediator.notificar(this, "hackAtivado", null);
        } else {
            System.out.println("[Deck] Hacking indisponível no momento.");
        }
    }
}
