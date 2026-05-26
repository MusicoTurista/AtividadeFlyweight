package main;

public class GotaChuva implements ParticulaClima {

    private final String simbolo = "~";
    private final int velocidade = 10;

    @Override
    public String render(int x, int y) {

        return "Chuva " + simbolo + " velocidade=" + velocidade + " posição=(" + x + "," + y + ")";
    }

}
