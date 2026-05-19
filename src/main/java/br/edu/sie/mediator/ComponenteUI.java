package br.edu.sie.mediator;

public abstract class ComponenteUI {
    protected MediatorLoja mediator;

    public ComponenteUI(MediatorLoja mediator) {
        this.mediator = mediator;
    }
}
