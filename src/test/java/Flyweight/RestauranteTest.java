package Flyweight;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class RestauranteTest {

    @Test
    void deveServirPedido() {

        PratoFlyweight prato =
                FabricaPrato.getPrato(
                        "Lasanha"
                );

        Pedido pedido =
                new Pedido("5", prato);

        assertEquals(
                "Servindo Lasanha para mesa 5",
                pedido.servirPedido()
        );
    }

    @Test
    void deveCompartilharObjetos() {

        PratoFlyweight prato1 =
                FabricaPrato.getPrato(
                        "Pizza"
                );

        PratoFlyweight prato2 =
                FabricaPrato.getPrato(
                        "Pizza"
                );

        assertSame(
                prato1,
                prato2
        );
    }

    @Test
    void deveTerSomenteUmObjetoCompartilhado() {

        FabricaPrato.limpar();

        FabricaPrato.getPrato("Pizza");

        FabricaPrato.getPrato("Pizza");

        FabricaPrato.getPrato("Pizza");

        assertEquals(
                1,
                FabricaPrato.getTotalPratos()
        );
    }
}
