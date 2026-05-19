package br.edu.sie.cyberpunk;

import br.edu.sie.mediator.BotaoComprar;
import br.edu.sie.mediator.DisplaySeptims;
import br.edu.sie.mediator.ListaItens;

public class CyberpunkApp {
    public static void main(String[] args) {
        System.out.println("=== BEM-VINDO AO RIPPERDOC DE WATSON, NIGHT CITY ===\n");

        RipperdocMediator ripperdoc = new RipperdocMediator();

        // Componentes da Etapa I — intocados desde Skyrim
        ListaItens lista      = new ListaItens(ripperdoc);
        DisplaySeptims eddies = new DisplaySeptims(ripperdoc, 3000);
        BotaoComprar botao    = new BotaoComprar(ripperdoc);

        // Camadas exclusivas da Etapa III
        StreetCred     cred      = new StreetCred(ripperdoc, 45);
        DeckNetrunner  deck      = new DeckNetrunner(ripperdoc);
        SistemaProcurado ncpd   = new SistemaProcurado(ripperdoc);

        ripperdoc.registrarComponentes(lista, eddies, botao, cred, deck, ncpd);

        // ── FLUXO 1: Compra normal de item padrão (Street Cred OK, saldo OK) ──
        System.out.println(">> V seleciona implante ocular básico");
        lista.selecionarItem("Implante Ocular Kiroshi");
        System.out.println(">> V compra normalmente");
        botao.clicar();

        System.out.println("\n------------------------------------------------\n");

        // ── FLUXO 2: Tentativa de item Cromo (exige Cred >= 60, V tem 45) ──
        System.out.println(">> V tenta acessar implante de nível Cromo");
        lista.selecionarItem("Braço Gorila Militech");
        System.out.println(">> V tenta comprar — Street Cred insuficiente");
        botao.clicar();

        System.out.println("\n------------------------------------------------\n");

        // ── FLUXO 3: Item raro (Cred OK), mas saldo insuficiente → hack ──
        System.out.println(">> V seleciona Lâminas Mantis (2500 eddies, V tem 2200 após compra anterior)");
        lista.selecionarItem("Lâminas Mantis");
        System.out.println(">> V não tem eddies suficientes — ativa o Deck de Netrunner");
        deck.hackear();
        System.out.println(">> V compra pelo preço hackeado (1250 eddies)");
        botao.clicar();

        System.out.println("\n------------------------------------------------\n");

        // ── FLUXO 4: Segundo hack — nível procurado sobe a 4 estrelas, bloqueio total ──
        System.out.println(">> V tenta hackear novamente para o Braço Gorila");
        lista.selecionarItem("Lâminas Mantis");
        deck.hackear();
        System.out.println(">> V tenta comprar — NCPD bloqueou todas as transações");
        botao.clicar();
    }
}
