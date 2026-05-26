package test;

import main.FabricaParticulas;
import main.ParticulaClima;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;


public class ParticulaTest {
    @Test
    void deveReutilizarFlyweight() {
        ParticulaClima p1 = FabricaParticulas.getParticula("chuva");
        ParticulaClima p2 = FabricaParticulas.getParticula("chuva");
        assertEquals(p1, p2);
    }

    @Test
    void deveCriarDoisTipos() {
        FabricaParticulas.getParticula("chuva");
        FabricaParticulas.getParticula("neve");
        assertEquals(2, FabricaParticulas.getTotalParticulas());
    }

    @Test
    void deveRenderizarEstadoExterno() {
        String resultado = FabricaParticulas.getParticula("chuva").render(15, 20);
        assertEquals("Chuva ~ velocidade=10 posição=(15,20)", resultado);
    }
}
