package com.kodilla.tictactoe;

import com.kodilla.tictactoe.board.Board;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class TicTacToeTestSuite {

    @BeforeAll
    static void beforeAllTests() {
        System.out.println("Starting Test Suite");
    }

    @Test
    void shouldDetectRowWin() {
        Board board = new Board();
        board.makeMove(0, 0, 'X');
        board.makeMove(0, 1, 'X');
        board.makeMove(0, 2, 'X');

        assertTrue(board.checkWin('X'));
    }

    @Test
    void shouldDetectColumnWin() {
        Board board = new Board();
        board.makeMove(0, 1, 'O');
        board.makeMove(1, 1, 'O');
        board.makeMove(2, 1, 'O');

        assertTrue(board.checkWin('O'));
    }

    @Test
    void shouldDetectDiagonalWin() {
        Board board = new Board();
        board.makeMove(0, 0, 'X');
        board.makeMove(1, 1, 'X');
        board.makeMove(2, 2, 'X');

        assertTrue(board.checkWin('X'));
    }

    @Test
    void shouldNotDetectWinWhenNoWinningLine() {
        Board board = new Board();
        board.makeMove(0, 0, 'X');
        board.makeMove(0, 1, 'O');
        board.makeMove(0, 2, 'X');

        assertFalse(board.checkWin('X'));
        assertFalse(board.checkWin('O'));
    }

    @Test
    void shouldDetectDraw() {
        Board board = new Board();

        board.makeMove(0, 0, 'X');
        board.makeMove(0, 1, 'O');
        board.makeMove(0, 2, 'X');

        board.makeMove(1, 0, 'X');
        board.makeMove(1, 1, 'O');
        board.makeMove(1, 2, 'X');

        board.makeMove(2, 0, 'O');
        board.makeMove(2, 1, 'X');
        board.makeMove(2, 2, 'O');

        assertTrue(board.isDraw());
    }
}
