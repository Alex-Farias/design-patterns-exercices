package br.edu.sie.rdr2;

import br.edu.sie.mediator.BotaoComprar;
import br.edu.sie.mediator.ComponenteUI;
import br.edu.sie.mediator.DisplaySeptims;
import br.edu.sie.mediator.ListaItens;
import br.edu.sie.mediator.MediatorLoja;

public class SheriffMediator implements MediatorLoja {

    // Componentes herdados da Etapa I — não foram modificados
    private ListaItens listaItens;
    private DisplaySeptims displayDolares;
    private BotaoComprar botaoComprar;

    // Novos participantes da Etapa II
    private SistemaHonra sistemaHonra;
    private BotaoAmeaca botaoAmeaca;

    private final int PRECO_BASE = 30;
    private final int CUSTO_HONRA_AMEACA = 25;
    private final int HONRA_MINIMA_TRANSACAO = 10;

    public void registrarComponentes(ListaItens lista, DisplaySeptims dolares,
                                     BotaoComprar comprar, SistemaHonra honra, BotaoAmeaca ameaca) {
        this.listaItens = lista;
        this.displayDolares = dolares;
        this.botaoComprar = comprar;
        this.sistemaHonra = honra;
        this.botaoAmeaca = ameaca;
    }

    @Override
    public void notificar(ComponenteUI remetente, String evento, Object contexto) {
        if (remetente == listaItens && "itemSelecionado".equals(evento)) {
            avaliarOpcoes();
        } else if (remetente == botaoComprar && "cliqueComprar".equals(evento)) {
            processarCompra();
        } else if (remetente == botaoAmeaca && "cliqueAmeaca".equals(evento)) {
            processarAmeaca();
        } else if (remetente == sistemaHonra && "honraAlterada".equals(evento)) {
            reavaliarAposAlteracaoDeHonra();
        }
    }

    private void avaliarOpcoes() {
        String item = listaItens.getItemSelecionado();
        if (item == null) return;

        // Transação pacífica: exige dinheiro suficiente E honra mínima
        boolean podeComprar = !sistemaHonra.isTransacoesPacificasBloqueadas()
                && sistemaHonra.getPontos() >= HONRA_MINIMA_TRANSACAO
                && displayDolares.getSaldo() >= PRECO_BASE;

        botaoComprar.setHabilitado(podeComprar);

        // Ameaça sempre disponível quando há item selecionado
        botaoAmeaca.setHabilitado(true);

        if (!podeComprar) {
            System.out.println("[Sheriff] Transação pacífica indisponível. " +
                    (sistemaHonra.isTransacoesPacificasBloqueadas()
                            ? "Você não é bem-vindo aqui."
                            : "Dinheiro ou reputação insuficientes."));
        }
    }

    private void processarCompra() {
        System.out.println("[Mercador] 'Muito obrigado, parceiro.'");
        displayDolares.deduzir(PRECO_BASE);
        botaoComprar.setHabilitado(false);
        botaoAmeaca.setHabilitado(false);
        System.out.println("[Sistema] " + listaItens.getItemSelecionado() + " adicionado ao inventário.");
    }

    private void processarAmeaca() {
        System.out.println("[Mercador] 'Tá bom, tá bom! Pode pegar!'");

        // Item entregue sem custo financeiro
        System.out.println("[Sistema] " + listaItens.getItemSelecionado() + " obtido pela força.");

        // Consequência social: reduz honra (isso dispara notificação de volta ao mediador)
        sistemaHonra.reduzirHonra(CUSTO_HONRA_AMEACA);

        botaoComprar.setHabilitado(false);
        botaoAmeaca.setHabilitado(false);
    }

    private void reavaliarAposAlteracaoDeHonra() {
        // Se a honra caiu ao ponto de bloquear, garante que o botão de compra está desabilitado
        if (sistemaHonra.isTransacoesPacificasBloqueadas()) {
            botaoComprar.setHabilitado(false);
            System.out.println("[Sheriff] Compras pacíficas permanentemente bloqueadas nesta cidade.");
        }
    }
}
