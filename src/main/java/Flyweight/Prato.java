package Flyweight;

public class Prato implements PratoFlyweight {

    private String nome;

    public Prato(String nome) {
        this.nome = nome;
    }

    @Override
    public String servir(String mesa) {

        return "Servindo "
                + nome
                + " para mesa "
                + mesa;
    }
}
