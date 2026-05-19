package br.edu.sie.cyberpunk;

import br.edu.sie.mediator.ComponenteUI;
import br.edu.sie.mediator.MediatorLoja;

public class StreetCred extends ComponenteUI {

    public enum Tier { STANDARD, RARO, CROMO }

    private int pontos;

    public StreetCred(MediatorLoja mediator, int pontosIniciais) {
        super(mediator);
        this.pontos = pontosIniciais;
    }

    public int getPontos() {
        return pontos;
    }

    public boolean podeAcessar(Tier tier) {
        return switch (tier) {
            case STANDARD -> true;
            case RARO     -> pontos >= 30;
            case CROMO    -> pontos >= 60;
        };
    }

    public void ganharCred(int valor) {
        this.pontos += valor;
        System.out.println("[Street Cred] Reputação aumentou. Cred atual: " + this.pontos);
        mediator.notificar(this, "credAlterado", this.pontos);
    }
}
