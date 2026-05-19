package br.edu.sie.rdr2;

import br.edu.sie.mediator.ComponenteUI;
import br.edu.sie.mediator.MediatorLoja;

public class SistemaHonra extends ComponenteUI {
    private int pontos;
    private boolean transacoesPacificasBloqueadas = false;

    public SistemaHonra(MediatorLoja mediator, int pontosIniciais) {
        super(mediator);
        this.pontos = pontosIniciais;
    }

    public int getPontos() {
        return pontos;
    }

    public boolean isTransacoesPacificasBloqueadas() {
        return transacoesPacificasBloqueadas;
    }

    public void reduzirHonra(int valor) {
        this.pontos -= valor;
        System.out.println("[Honra] Reputação caiu. Honra atual: " + this.pontos + " pontos.");
        if (this.pontos <= 0) {
            this.transacoesPacificasBloqueadas = true;
            System.out.println("[Honra] AVISO: Reputação destruída. Transações pacíficas bloqueadas.");
        }
        mediator.notificar(this, "honraAlterada", this.pontos);
    }
}
