package br.edu.sie.rdr2;

import br.edu.sie.mediator.ComponenteUI;
import br.edu.sie.mediator.MediatorLoja;

public class BotaoAmeaca extends ComponenteUI {
    private boolean habilitado = false;

    public BotaoAmeaca(MediatorLoja mediator) {
        super(mediator);
    }

    public void setHabilitado(boolean habilitado) {
        this.habilitado = habilitado;
        System.out.println("[UI] Botão 'Ameaçar' habilitado? " + (this.habilitado ? "Sim" : "Não"));
    }

    public void clicar() {
        if (habilitado) {
            System.out.println("[UI] Arthur aponta o revólver. Ameaça registrada.");
            mediator.notificar(this, "cliqueAmeaca", null);
        } else {
            System.out.println("[UI] Ação negada. Botão 'Ameaçar' está desabilitado.");
        }
    }
}
