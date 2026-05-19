package br.edu.sie.mediator;

public interface MediatorLoja {
    void notificar(ComponenteUI remetente, String evento, Object contexto);
}
