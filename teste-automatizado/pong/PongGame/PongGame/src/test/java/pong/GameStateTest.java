package test.java.pong;


import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import pong.input.KeyManager;
import pong.states.GameState;

class GameStateTest {

    //  C7 — Inicialização do jogo (GameState inicia corretamente)
    @Test
    void deveInicializarSemErro(){
        GameState gs = new GameState();

        assertDoesNotThrow(() -> {
            gs.init();
        }, "init não deve lançar erro");
    }

    //  C7 — Atualização do jogo (sem verificação de bola, pois é privada)
    @Test
    void updateNaoDeveGerarErro(){
        GameState gs = new GameState();
        gs.init();

        assertDoesNotThrow(() -> {
            gs.update();
        }, "update não deve lançar erro");
    }

    //  C5 — Teclas de movimento do jogador 1/2 são processadas (teste indireto)
    @Test
    void deveExecutarQuandoTeclasPressionadas(){
        GameState gs = new GameState();
        gs.init();

        KeyManager.w = true;
        KeyManager.s = true;
        KeyManager.up = true;
        KeyManager.down = true;

        assertDoesNotThrow(() -> {
            gs.update();
        }, "update com teclas pressionadas não deve lançar erro");
    }

    //  C9 — Reinicialização da bola (não verificável diretamente)
    @Test
    void deveExecutarStartSemErro(){
        GameState gs = new GameState();
        gs.init();

        assertDoesNotThrow(() -> {
            gs.start();
        }, "start não deve lançar erro");
    }

    // C7 - Sem colisão, updates sucessivos não devem quebrar a lógica do jogo
    @Test
    void updateSemColisaoNaoDeveGerarErro() {
        GameState gs = new GameState();
        gs.init();

        assertDoesNotThrow(() -> {
            for (int i = 0; i < 20; i++) {
                gs.update();
            }
        }, "Sem colisão, o jogo deve continuar atualizando normalmente");
    }

    // C9 - Múltiplos reinícios não devem causar falha de reinício (erro de lógica)
    @Test
    void multiplosStartNaoDevemGerarErro() {
        GameState gs = new GameState();
        gs.init();

        assertDoesNotThrow(() -> {
            gs.start();
            gs.start(); // chamar de novo para garantir que não quebra
        }, "Chamadas repetidas de start não devem causar erro de reinício");
    }
}
