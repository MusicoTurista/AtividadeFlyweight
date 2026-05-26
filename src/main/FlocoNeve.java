package main;

public class FlocoNeve implements ParticulaClima {

    private final String simbolo = "*";
    private final int velocidade = 3;

    @Override
    public String render(int x, int y) {

        return "Neve " + simbolo + " velocidade=" + velocidade + " posição=(" + x + "," + y + ")";
    }

}
