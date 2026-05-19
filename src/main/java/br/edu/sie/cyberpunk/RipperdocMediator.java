package br.edu.sie.cyberpunk;

import br.edu.sie.mediator.BotaoComprar;
import br.edu.sie.mediator.ComponenteUI;
import br.edu.sie.mediator.DisplaySeptims;
import br.edu.sie.mediator.ListaItens;
import br.edu.sie.mediator.MediatorLoja;

import java.util.Map;

public class RipperdocMediator implements MediatorLoja {

    // Componentes da Etapa I — reutilizados sem nenhuma alteração
    private ListaItens listaItens;
    private DisplaySeptims displayEddies;
    private BotaoComprar botaoComprar;

    // Camadas adicionadas na Etapa III
    private StreetCred streetCred;
    private DeckNetrunner deck;
    private SistemaProcurado sistemaProcurado;

    // Catálogo de itens: nome → [preço, tier]
    private static final Map<String, Object[]> CATALOGO = Map.of(
        "Implante Ocular Kiroshi",  new Object[]{ 800,  StreetCred.Tier.STANDARD },
        "Lâminas Mantis",           new Object[]{ 2500, StreetCred.Tier.RARO     },
        "Braço Gorila Militech",    new Object[]{ 5000, StreetCred.Tier.CROMO    }
    );

    private boolean modoHack = false;

    public void registrarComponentes(ListaItens lista, DisplaySeptims eddies, BotaoComprar comprar,
                                     StreetCred cred, DeckNetrunner deck, SistemaProcurado procurado) {
        this.listaItens      = lista;
        this.displayEddies   = eddies;
        this.botaoComprar    = comprar;
        this.streetCred      = cred;
        this.deck            = deck;
        this.sistemaProcurado = procurado;
    }

    @Override
    public void notificar(ComponenteUI remetente, String evento, Object contexto) {
        if (remetente == listaItens && "itemSelecionado".equals(evento)) {
            modoHack = false; // reset ao selecionar novo item
            avaliarTransacao();
        } else if (remetente == botaoComprar && "cliqueComprar".equals(evento)) {
            processarCompra();
        } else if (remetente == deck && "hackAtivado".equals(evento)) {
            processarHack();
        } else if (remetente == sistemaProcurado && "nivelProcuradoAlterado".equals(evento)) {
            if (sistemaProcurado.isBloqueado()) bloquearTudo();
        }
    }

    private void avaliarTransacao() {
        if (sistemaProcurado.isBloqueado()) {
            bloquearTudo();
            return;
        }

        String item = listaItens.getItemSelecionado();
        Object[] dados = CATALOGO.get(item);
        if (dados == null) {
            System.out.println("[Ripperdoc] Item desconhecido no catálogo.");
            return;
        }

        int preco = (int) dados[0];
        StreetCred.Tier tier = (StreetCred.Tier) dados[1];

        boolean credSuficiente = streetCred.podeAcessar(tier);
        boolean saldoSuficiente = displayEddies.getSaldo() >= preco;

        System.out.printf("[Ripperdoc] Item: %s | Preço: %d eddies | Tier: %s%n", item, preco, tier);

        if (!credSuficiente) {
            System.out.println("[Ripperdoc] Street Cred insuficiente para este implante.");
        }

        botaoComprar.setHabilitado(credSuficiente && saldoSuficiente);
        deck.setHabilitado(credSuficiente && !saldoSuficiente); // hack só faz sentido quando sem grana
    }

    private void processarCompra() {
        String item = listaItens.getItemSelecionado();
        Object[] dados = CATALOGO.get(item);
        int preco = modoHack ? (int) dados[0] / 2 : (int) dados[0];

        System.out.printf("[Ripperdoc] Instalando %s por %d eddies...%n", item, preco);
        displayEddies.deduzir(preco);
        botaoComprar.setHabilitado(false);
        deck.setHabilitado(false);
        System.out.println("[Sistema] " + item + " instalado com sucesso.");

        modoHack = false;
    }

    private void processarHack() {
        String item = listaItens.getItemSelecionado();
        Object[] dados = CATALOGO.get(item);
        int precoHack = (int) dados[0] / 2;

        System.out.println("[Ripperdoc] Segurança comprometida. Preço forçado: " + precoHack + " eddies.");
        modoHack = true;

        // Alerta ao sistema de procurado — consequência do hack
        sistemaProcurado.registrarAlerta(2);

        // Habilita compra se agora o saldo cobre o preço reduzido
        botaoComprar.setHabilitado(!sistemaProcurado.isBloqueado()
                && displayEddies.getSaldo() >= precoHack);
        deck.setHabilitado(false);
    }

    private void bloquearTudo() {
        botaoComprar.setHabilitado(false);
        deck.setHabilitado(false);
    }
}
