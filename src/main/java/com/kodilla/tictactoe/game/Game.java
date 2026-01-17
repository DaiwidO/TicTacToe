package com.kodilla.tictactoe.game;

import com.kodilla.tictactoe.Difficulty;
import com.kodilla.tictactoe.board.Board;

import java.util.List;
import java.util.Random;

public class Game {

    private final Board board = new Board();
    private char currentPlayer = 'X';
    private final Random random = new Random();

    public Board getBoard() {
        return board;
    }

    public char getCurrentPlayerChar() {
        return currentPlayer;
    }

    public void switchPlayer() {
        currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
    }

    public void resetGame() {
        board.clear();
        currentPlayer = 'X';
    }

    public int[] getBotMove(Difficulty difficulty) {

        List<int[]> free = board.getFreeCells();
        if (free.isEmpty()) return null;

        if (difficulty == Difficulty.EASY)
            return free.get(random.nextInt(free.size()));

        if (difficulty == Difficulty.MEDIUM && random.nextBoolean())
            return free.get(random.nextInt(free.size()));

        for (int[] m : free) {
            board.makeMove(m[0], m[1], currentPlayer);
            if (board.checkWin(currentPlayer)) {
                board.makeMove(m[0], m[1], ' ');
                return m;
            }
            board.makeMove(m[0], m[1], ' ');
        }

        char enemy = currentPlayer == 'X' ? 'O' : 'X';

        for (int[] m : free) {
            board.makeMove(m[0], m[1], enemy);
            if (board.checkWin(enemy)) {
                board.makeMove(m[0], m[1], ' ');
                return m;
            }
            board.makeMove(m[0], m[1], ' ');
        }

        return free.get(0);
    }
}