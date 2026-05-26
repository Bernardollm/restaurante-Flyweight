package Flyweight;

public class Pedido {

    private String mesa;
    private PratoFlyweight prato;

    public Pedido(
            String mesa,
            PratoFlyweight prato
    ) {

        this.mesa = mesa;
        this.prato = prato;
    }

    public String servirPedido() {

        return prato.servir(mesa);
    }
}
