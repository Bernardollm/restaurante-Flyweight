package Flyweight;

import java.util.HashMap;
import java.util.Map;

public class FabricaPrato {

    private static Map<String, PratoFlyweight>
            pratos = new HashMap<>();

    public static PratoFlyweight
    getPrato(String nome) {

        PratoFlyweight prato =
                pratos.get(nome);

        if (prato == null) {

            prato = new Prato(nome);

            pratos.put(nome, prato);
        }

        return prato;
    }

    public static int getTotalPratos() {
        return pratos.size();
    }

    public static void limpar() {
        pratos.clear();
    }
}
