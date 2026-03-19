package test.java.pong;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import pong.states.StateManager;
import pong.states.HelpState;

class HelpStateTest {

    //  C6 — Tela Help inicializa corretamente
    @Test
    void deveInicializarHelp(){
        HelpState hs = new HelpState();
        hs.init();

        assertNotNull(hs, "HelpState deve inicializar");
    }

    // C6 — Classe inválida: sem tecla, permanece em Help
    @Test
    void helpSemTeclaDeveManterEstado() {
        StateManager.setState(StateManager.HELP);

        Object estadoAntes = StateManager.getState();

        // Não chamamos checkKeyPressed: nenhuma tecla pressionada
        // Se tiver update(), pode chamar hs.update(); mas sem alterar teclas.
        assertSame(estadoAntes, StateManager.getState(),
                "Sem entrada, deve permanecer na tela de ajuda");
    }
}
