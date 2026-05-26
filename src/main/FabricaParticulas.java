package main;

import java.util.HashMap;
import java.util.Map;

public class FabricaParticulas {

    private static Map<String, ParticulaClima> particulas = new HashMap<>();

    public static ParticulaClima getParticula(String tipo) {

        ParticulaClima particula = particulas.get(tipo);

        if (particula == null) {
            if (tipo.equals("chuva")) {
                particula = new GotaChuva();
            } else if (tipo.equals("neve")) {
                particula = new FlocoNeve();
            } else {
                throw new IllegalArgumentException("Tipo inválido");
            }
            particulas.put(tipo, particula);
        }
        return particula;
    }

    public static int getTotalParticulas() {
        return particulas.size();
    }

}
