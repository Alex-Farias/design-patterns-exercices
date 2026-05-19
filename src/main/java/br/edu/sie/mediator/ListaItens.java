package br.edu.sie.mediator;

public class ListaItens extends ComponenteUI {
    private String itemSelecionado;

    public ListaItens(MediatorLoja mediator) {
        super(mediator);
    }

    public void selecionarItem(String item) {
        this.itemSelecionado = item;
        System.out.println("[UI] Item selecionado na forja: " + item);
        mediator.notificar(this, "itemSelecionado", item);
    }

    public String getItemSelecionado() {
        return itemSelecionado;
    }
}
