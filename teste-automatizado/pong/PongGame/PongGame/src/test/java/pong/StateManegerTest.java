package test.java.pong;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import pong.states.StateManager;

class StateManagerTest {

    //  C3 — ESC  muda pro MENU
    @Test
    void deveSetarMenu(){
        StateManager sm = new StateManager();
        StateManager.setState(StateManager.MENU);

        assertNotNull(StateManager.getState(), "Estado MENU deve existir");
    }

    //  C6 — Muda pro HELP
    @Test
    void deveSetarHelp(){
        StateManager sm = new StateManager();
        StateManager.setState(StateManager.HELP);

        assertNotNull(StateManager.getState(), "Estado HELP deve existir");
    }
}
