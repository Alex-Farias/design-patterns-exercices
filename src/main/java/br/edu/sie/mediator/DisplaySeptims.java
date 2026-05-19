package br.edu.sie.mediator;

public class DisplaySeptims extends ComponenteUI {
    private int saldo;

    public DisplaySeptims(MediatorLoja mediator, int saldoInicial) {
        super(mediator);
        this.saldo = saldoInicial;
    }

    public int getSaldo() {
        return saldo;
    }

    public void deduzir(int valor) {
        this.saldo -= valor;
        System.out.println("[UI] Ouro deduzido. Saldo atual: " + this.saldo + " Septims.");
    }
}
