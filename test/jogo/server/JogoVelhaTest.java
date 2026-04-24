package jogo.server;

import jogo.lib.ServerMessage;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class JogoVelhaTest {

    private JogoVelha game;

    @BeforeEach
    void setUp() {
        game = new JogoVelha();
    }

    @Test
    void initialStateIsCorrect() {
        ServerMessage status = game.getGameStatus();
        assertEquals(1, status.getTurn());
        assertEquals(0, status.getWinner());
        assertFalse(status.getIsGameOver());
        assertEquals(0, status.getQ1());
        assertEquals(0, status.getQ9());
    }

    @Test
    void player1CanMoveOnTheirTurn() {
        ServerMessage status = game.execute(1, 1);
        assertEquals(1, status.getQ1());
    }

    @Test
    void player2CannotMoveOnPlayer1Turn() {
        ServerMessage status = game.execute(2, 1);
        assertEquals(0, status.getQ1());
        assertEquals(1, status.getTurn());
    }

    @Test
    void turnAlternatesBetweenPlayers() {
        game.execute(1, 1);
        ServerMessage status = game.execute(2, 2);
        assertEquals(2, status.getQ2());
        assertEquals(1, status.getTurn());
    }

    @Test
    void cannotOverwriteOccupiedSquare() {
        game.execute(1, 5);
        ServerMessage status = game.execute(2, 5);
        assertEquals(1, status.getQ5());
    }

    @Test
    void player1WinsWithTopRow() {
        game.execute(1, 1);
        game.execute(2, 4);
        game.execute(1, 2);
        game.execute(2, 5);
        ServerMessage status = game.execute(1, 3);

        assertTrue(status.getIsGameOver());
        assertEquals(1, status.getWinner());
    }

    @Test
    void player2WinsWithMiddleRow() {
        game.execute(1, 1);
        game.execute(2, 4);
        game.execute(1, 2);
        game.execute(2, 5);
        game.execute(1, 9);
        ServerMessage status = game.execute(2, 6);

        assertTrue(status.getIsGameOver());
        assertEquals(2, status.getWinner());
    }

    @Test
    void player1WinsWithDiagonal() {
        game.execute(1, 1);
        game.execute(2, 2);
        game.execute(1, 5);
        game.execute(2, 3);
        ServerMessage status = game.execute(1, 9);

        assertTrue(status.getIsGameOver());
        assertEquals(1, status.getWinner());
    }

    @Test
    void player1WinsWithAntiDiagonal() {
        game.execute(1, 3);
        game.execute(2, 1);
        game.execute(1, 5);
        game.execute(2, 2);
        ServerMessage status = game.execute(1, 7);

        assertTrue(status.getIsGameOver());
        assertEquals(1, status.getWinner());
    }

    @Test
    void drawWhenAllSquaresFilledWithNoWinner() {
        // X O X
        // X X O
        // O X O
        game.execute(1, 1);
        game.execute(2, 2);
        game.execute(1, 3);
        game.execute(2, 6);
        game.execute(1, 4);
        game.execute(2, 7);
        game.execute(1, 5);
        game.execute(2, 9);
        ServerMessage status = game.execute(1, 8);

        assertTrue(status.getIsGameOver());
        assertEquals(0, status.getWinner());
    }

    @Test
    void noMovesAllowedAfterGameOver() {
        game.execute(1, 1);
        game.execute(2, 4);
        game.execute(1, 2);
        game.execute(2, 5);
        game.execute(1, 3);

        ServerMessage status = game.execute(2, 6);
        assertEquals(0, status.getQ6());
    }

    @Test
    void player1WinsWithLeftColumn() {
        game.execute(1, 1);
        game.execute(2, 2);
        game.execute(1, 4);
        game.execute(2, 5);
        ServerMessage status = game.execute(1, 7);

        assertTrue(status.getIsGameOver());
        assertEquals(1, status.getWinner());
    }

    @Test
    void getWinnerReturnsCorrectWinner() {
        game.execute(1, 1);
        game.execute(2, 4);
        game.execute(1, 2);
        game.execute(2, 5);
        game.execute(1, 3);

        assertEquals(1, game.getWinner());
    }
}
