package test.java.pong;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import pong.elements.Player;
import pong.game.Game;

class PlayerTest {

    //  C4 — Move para baixo
    @Test
    void deveMoverParaBaixo() {
        Player p = new Player(10, 100, 1);
        int esperado = 100 + 5;

        p.move(0);

        assertEquals(esperado, p.y, "Raquete deve mover para baixo 5px");
    }

    //  C4 — Move para cima
    @Test
    void deveMoverParaCima() {
        Player p = new Player(10, 100, 1);
        int esperado = 100 - 5;

        p.move(1);

        assertEquals(esperado, p.y, "Raquete deve mover para cima 5px");
    }

    //  C5 — Limite superior
    @Test
    void naoDeveAtravessarLimiteSuperior() {
        Player p = new Player(10, 80 + 5, 1);
        int esperado = p.y;

        p.move(1);

        assertEquals(esperado, p.y, "Raquete não deve subir além do limite");
    }

    //  C5 — Limite inferior
    @Test
    void naoDeveAtravessarLimiteInferior() {
        Player p = new Player(10, 100, 1);

        int limiteInferior = Game.height - p.height - 5;
        p.y = limiteInferior;

        int esperado = p.y;

        p.move(0);

        assertEquals(esperado, p.y, "Raquete não deve descer além do limite");
    }

    //  C8 — Score incrementa
    @Test
    void deveIncrementarScore() {
        Player p = new Player(10, 100, 1);

        p.incScore();

        assertEquals(1, p.getScore(), "Score deve aumentar em 1");
    }

    // C8 - Pontuação não deve ser negativa (classe inválida)
    @Test
    void naoDeveIniciarComScoreNegativo() {
        Player p = new Player(10, 100, 1);

        assertTrue(p.getScore() >= 0,
                "Pontuação inicial não pode ser negativa");
    }
}
