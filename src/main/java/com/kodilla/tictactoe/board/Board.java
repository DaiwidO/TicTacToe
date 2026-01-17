package com.kodilla.tictactoe.board;

import java.util.ArrayList;
import java.util.List;

public class Board {

    private final char[][] board = new char[3][3];

    public Board() {
        clear();
    }

    public void clear() {
        for (int r = 0; r < 3; r++)
            for (int c = 0; c < 3; c++)
                board[r][c] = ' ';
    }

    public boolean isEmpty(int r, int c) {
        return board[r][c] == ' ';
    }

    public void makeMove(int r, int c, char symbol) {
        board[r][c] = symbol;
    }

    public List<int[]> getFreeCells() {
        List<int[]> list = new ArrayList<>();
        for (int r = 0; r < 3; r++)
            for (int c = 0; c < 3; c++)
                if (board[r][c] == ' ')
                    list.add(new int[]{r, c});
        return list;
    }

    public boolean checkWin(char s) {
        return getWinningLine(s) != null;
    }

    public boolean isDraw() {
        return getFreeCells().isEmpty();
    }

    public int[][] getWinningLine(char s) {

        for (int r = 0; r < 3; r++)
            if (board[r][0] == s && board[r][1] == s && board[r][2] == s)
                return new int[][]{{r,0},{r,1},{r,2}};

        for (int c = 0; c < 3; c++)
            if (board[0][c] == s && board[1][c] == s && board[2][c] == s)
                return new int[][]{{0,c},{1,c},{2,c}};

        if (board[0][0] == s && board[1][1] == s && board[2][2] == s)
            return new int[][]{{0,0},{1,1},{2,2}};

        if (board[0][2] == s && board[1][1] == s && board[2][0] == s)
            return new int[][]{{0,2},{1,1},{2,0}};

        return null;
    }
}