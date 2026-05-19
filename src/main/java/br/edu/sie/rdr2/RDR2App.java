package br.edu.sie.rdr2;

import br.edu.sie.mediator.BotaoComprar;
import br.edu.sie.mediator.DisplaySeptims;
import br.edu.sie.mediator.ListaItens;

public class RDR2App {
    public static void main(String[] args) {
        System.out.println("=== BEM-VINDO À LOJA DE RHODES, NOVO HANOVER ===\n");

        SheriffMediator sheriff = new SheriffMediator();

        // Componentes da Etapa I — reutilizados sem nenhuma alteração
        ListaItens lista = new ListaItens(sheriff);
        DisplaySeptims dolares = new DisplaySeptims(sheriff, 50);
        BotaoComprar botaoComprar = new BotaoComprar(sheriff);

        // Novos componentes da Etapa II
        SistemaHonra honra = new SistemaHonra(sheriff, 60);
        BotaoAmeaca botaoAmeaca = new BotaoAmeaca(sheriff);

        sheriff.registrarComponentes(lista, dolares, botaoComprar, honra, botaoAmeaca);

        // FLUXO 1: Compra pacífica com honra e dinheiro suficientes
        System.out.println(">> AÇÃO: Arthur seleciona uma Espingarda");
        lista.selecionarItem("Espingarda Dupla");
        System.out.println(">> AÇÃO: Arthur compra normalmente");
        botaoComprar.clicar();

        System.out.println("\n------------------------------------------------\n");

        // FLUXO 2: Arthur opta por intimidar (honra: 60, dinheiro: 20 — insuficiente para compra)
        System.out.println(">> AÇÃO: Arthur seleciona Munição Premium");
        lista.selecionarItem("Munição Premium .45");
        System.out.println(">> AÇÃO: Arthur ameaça o comerciante");
        botaoAmeaca.clicar();

        System.out.println("\n------------------------------------------------\n");

        // FLUXO 3: Após a ameaça, honra caiu para 35 — transações pacíficas ainda possíveis?
        System.out.println(">> AÇÃO: Arthur tenta comprar novamente");
        lista.selecionarItem("Cantil de Whiskey");
        System.out.println(">> AÇÃO: Arthur tenta comprar normalmente");
        botaoComprar.clicar();

        System.out.println("\n------------------------------------------------\n");

        // FLUXO 4: Arthur ameaça de novo — honra vai a 10, bloqueio total
        System.out.println(">> AÇÃO: Arthur seleciona item e ameaça pela segunda vez");
        lista.selecionarItem("Faca de Caça");
        botaoAmeaca.clicar();
    }
}
