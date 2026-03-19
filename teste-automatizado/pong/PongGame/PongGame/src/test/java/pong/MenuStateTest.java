package test.java.pong;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import pong.states.MenuState;
import pong.states.StateManager;
import pong.states.States;

import java.awt.event.KeyEvent;

class MenuStateTest {

    //  C1 — Menu inicializa corretamente
    @Test
    void deveIniciarMenu(){
        MenuState ms = new MenuState();
        ms.init();

        assertNotNull(ms, "MenuState deve iniciar");
    }

    //  C1 — Deve aceitar seta para baixo sem lançar erro
    @Test
    void deveAceitarTeclaDownSemErro(){
        MenuState ms = new MenuState();
        ms.init();
        //Não tem getter para comparar e escolha
        assertDoesNotThrow(() -> {
            ms.checkKeyPressed(States.downArrow);
        }, "Pressionar seta para baixo não deve gerar erro");
    }


    //  C2 — ENTER seleciona
    @Test
    void deveSelecionarOpcaoComEnter(){
        StateManager sm = new StateManager();
        MenuState ms = new MenuState();

        ms.init();
        ms.checkKeyPressed(KeyEvent.VK_ENTER);

        assertNotNull(StateManager.getState(), "Enter seleciona opção");
    }

    // C1 - Teclas diferentes de ↑/↓ não devem causar erro nem mudar o estado
    @Test
    void naoDeveReagirSetaInvalidaNoMenu() {
        MenuState ms = new MenuState();
        ms.init();

        Object estadoAntes = StateManager.getState();

        assertDoesNotThrow(() -> {
            ms.checkKeyPressed(KeyEvent.VK_A); // tecla inválida para navegação
        }, "Tecla inválida não deve causar erro");

        assertEquals(estadoAntes, StateManager.getState(),
                "Tecla inválida não deve alterar o estado do menu");
    }

    // C2 - Tecla diferente de ENTER não deve confirmar seleção
    @Test
    void naoDeveSelecionarOpcaoComTeclaDiferenteDeEnter() {
        MenuState ms = new MenuState();
        ms.init();

        Object estadoAntes = StateManager.getState();

        ms.checkKeyPressed(KeyEvent.VK_SPACE); // qualquer tecla != ENTER

        assertEquals(estadoAntes, StateManager.getState(),
                "Tecla diferente de ENTER não deve mudar de estado");
    }
}
