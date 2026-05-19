package br.edu.sie.mediator;

public class FerreiroMediator implements MediatorLoja {
    private ListaItens listaItens;
    private DisplaySeptims displaySeptims;
    private BotaoComprar botaoComprar;

    private final int PRECO_ESPADA_FERRO = 50;

    public void registrarComponentes(ListaItens lista, DisplaySeptims septims, BotaoComprar botao) {
        this.listaItens = lista;
        this.displaySeptims = septims;
        this.botaoComprar = botao;
    }

    @Override
    public void notificar(ComponenteUI remetente, String evento, Object contexto) {
        if (remetente == listaItens && "itemSelecionado".equals(evento)) {
            avaliarCondicaoDeCompra();
        } else if (remetente == botaoComprar && "cliqueComprar".equals(evento)) {
            processarCompra();
        }
    }

    private void avaliarCondicaoDeCompra() {
        String item = listaItens.getItemSelecionado();
        if (item != null && displaySeptims.getSaldo() >= PRECO_ESPADA_FERRO) {
            botaoComprar.setHabilitado(true);
        } else {
            botaoComprar.setHabilitado(false);
        }
    }

    private void processarCompra() {
        System.out.println("[Ferreiro] 'Uma excelente escolha, guerreiro!'");
        displaySeptims.deduzir(PRECO_ESPADA_FERRO);
        botaoComprar.setHabilitado(false);
        System.out.println("[Sistema] " + listaItens.getItemSelecionado() + " adicionada ao inventário.");
    }
}
