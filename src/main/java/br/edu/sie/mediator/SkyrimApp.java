package br.edu.sie.mediator;

public class SkyrimApp {
    public static void main(String[] args) {
        System.out.println("--- BEM-VINDO À FORJA DE WHITERUN ---\n");

        FerreiroMediator ferreiro = new FerreiroMediator();

        ListaItens lista = new ListaItens(ferreiro);
        DisplaySeptims septims = new DisplaySeptims(ferreiro, 80);
        BotaoComprar botao = new BotaoComprar(ferreiro);

        ferreiro.registrarComponentes(lista, septims, botao);

        System.out.println(">> AÇÃO: Jogador clica na Espada de Ferro");
        lista.selecionarItem("Espada de Ferro");
        System.out.println(">> AÇÃO: Jogador clica em Comprar");
        botao.clicar();

        System.out.println("\n------------------------------------------------\n");

        System.out.println(">> AÇÃO: Jogador clica em outra Espada de Ferro");
        lista.selecionarItem("Espada de Ferro");
        System.out.println(">> AÇÃO: Jogador clica em Comprar");
        botao.clicar();
    }
}
