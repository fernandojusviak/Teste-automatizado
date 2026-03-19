package test.java.pong;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import pong.input.KeyManager;
import pong.states.StateManager;

import java.awt.event.KeyEvent;

class KeyManagerTest {

    //  C4 — Deve ativar movimento do jogador 1 (tecla W)
    // movimento do player pela tecla correta
    @Test
    void deveAtivarTeclaW(){
        StateManager sm = new StateManager();
        StateManager.setState(StateManager.MENU);

        KeyManager km = new KeyManager();

        km.keyPressed(new KeyEvent(new java.awt.Canvas(), 0, 0, 0, KeyEvent.VK_W, 'W'));
        km.update();

        assertTrue(KeyManager.w, "Tecla W deve estar ativa");
    }

    //  C4 — Deve desativar movimento do jogador 1 (tecla W)
    // relacionado ao controle do jogador
    @Test
    void deveDesativarTeclaW(){
        StateManager sm = new StateManager();
        StateManager.setState(StateManager.MENU);

        KeyManager km = new KeyManager();

        km.keyPressed(new KeyEvent(new java.awt.Canvas(), 0, 0, 0, KeyEvent.VK_W, 'W'));
        km.update();
        assertTrue(KeyManager.w);

        km.keyReleased(new KeyEvent(new java.awt.Canvas(), 0, 0, 0, KeyEvent.VK_W, 'W'));
        km.update();

        assertFalse(KeyManager.w, "Tecla W deve ser desativada");
    }

    // C4 / C5 - Tecla inválida não deve ativar movimento dos jogadores
    @Test
    void teclaInvalidaNaoDeveAtivarMovimento() {
        StateManager sm = new StateManager();
        StateManager.setState(StateManager.MENU);

        KeyManager km = new KeyManager();

        km.keyPressed(new KeyEvent(new java.awt.Canvas(), 0, 0, 0, KeyEvent.VK_A, 'A'));
        km.update();

        assertFalse(KeyManager.w, "Tecla inválida não deve ativar W");
        assertFalse(KeyManager.s, "Tecla inválida não deve ativar S");
        assertFalse(KeyManager.up, "Tecla inválida não deve ativar seta ↑");
        assertFalse(KeyManager.down, "Tecla inválida não deve ativar seta ↓");
    }

    // C3 - Tecla diferente de ESC não deve alterar o estado atual
    @Test
    void teclaDiferenteDeEscNaoAlteraEstado() {
        StateManager sm = new StateManager();
        // Ajuste aqui para um estado válido que você tenha, ex: GAME ou MENU
        StateManager.setState(StateManager.MENU);

        KeyManager km = new KeyManager();

        Object estadoAntes = StateManager.getState();

        km.keyPressed(new KeyEvent(new java.awt.Canvas(), 0, 0, 0, KeyEvent.VK_A, 'A'));
        km.update();

        assertEquals(estadoAntes, StateManager.getState(),
                "Tecla diferente de ESC não deve mudar o estado do jogo");
    }
}
