package br.edu.sie.cyberpunk;

import br.edu.sie.mediator.ComponenteUI;
import br.edu.sie.mediator.MediatorLoja;

public class SistemaProcurado extends ComponenteUI {

    private int nivel; // 0–5 estrelas
    private static final int NIVEL_MAXIMO = 5;
    private static final int NIVEL_BLOQUEIO = 4;

    public SistemaProcurado(MediatorLoja mediator) {
        super(mediator);
        this.nivel = 0;
    }

    public int getNivel() {
        return nivel;
    }

    public boolean isBloqueado() {
        return nivel >= NIVEL_BLOQUEIO;
    }

    public void registrarAlerta(int estrelas) {
        this.nivel = Math.min(this.nivel + estrelas, NIVEL_MAXIMO);
        System.out.println("[NCPD] Nível de procurado: " + "★".repeat(nivel) + "☆".repeat(NIVEL_MAXIMO - nivel));
        if (isBloqueado()) {
            System.out.println("[NCPD] V está queimado na cidade. Nenhum Ripperdoc vai atendê-lo.");
        }
        mediator.notificar(this, "nivelProcuradoAlterado", this.nivel);
    }
}
