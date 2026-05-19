package br.edu.sie.mediator;

public class BotaoComprar extends ComponenteUI {
    private boolean habilitado = false;

    public BotaoComprar(MediatorLoja mediator) {
        super(mediator);
    }

    public void setHabilitado(boolean habilitado) {
        this.habilitado = habilitado;
        System.out.println("[UI] Botão 'Comprar' habilitado? " + (this.habilitado ? "Sim" : "Não"));
    }

    public void clicar() {
        if (habilitado) {
            System.out.println("[UI] Clique no botão 'Comprar' registrado.");
            mediator.notificar(this, "cliqueComprar", null);
        } else {
            System.out.println("[UI] Ação negada. Botão 'Comprar' está desabilitado.");
        }
    }
}
