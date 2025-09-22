package org.example;

import java.util.Map;

public class Board {
    private CellState board[] = new CellState[9];
    /*
    Board indexes will be represented as:
        0 | 1 | 2
       ---+---+--
        3 | 4 | 5
       ---+---+--
        6 | 7 | 8
     */

    private boolean checkCells(int c1, int c2, int c3) {
        return  board[c1] == board[c2] && board[c2] == board[c3];
    }

    public CellState checkWin() {
        if (checkCells(0, 1, 2) && board[0] != CellState.FREE) {
            return board[0];
        } else if (checkCells(3, 4, 5) && board[3] != CellState.FREE) {
            return board[3];
        } else if (checkCells(6, 7, 8) && board[6] != CellState.FREE) {
            return board[6];
        }

        if (checkCells(0, 3, 6) && board[0] != CellState.FREE) {
            return board[0];
        } else if (checkCells(1, 4, 7) && board[3] != CellState.FREE) {
            return board[1];
        } else if (checkCells(2, 5, 8) && board[6] != CellState.FREE) {
            return board[2];
        }

        if (checkCells(0, 4, 8) && board[0] != CellState.FREE) {
            return board[0];
        } else if (checkCells(2, 4, 6) && board[3] != CellState.FREE) {
            return board[2];
        }

        return CellState.FREE;
    }

    public boolean isBoardFull() {
        for (CellState cell : board) {
            if (cell == CellState.FREE) {
                return  false;
            }
        }

        return  true;
    }

    public CellState getCell(int i) {
        return board[i];
    }

    public boolean isCellFree(int i) {
        return getCell(i) == CellState.FREE;
    }

    public boolean setCell(CellState state, int i, boolean override) {
        if (!override && !isCellFree(i)) {
            return false;
        }

        board[i] = state;
        return  true;
    }

    public boolean setCell(CellState state, int i) {
        return setCell(state, i, false);
    }

    public String renderBoard() {
        return String.format(" %s | %s | %s\n", stateToString(board[0]), stateToString(board[1]), stateToString(board[2])) +
                "---+---+---\n" +
                String.format(" %s | %s | %s\n", stateToString(board[3]), stateToString(board[4]), stateToString(board[5])) +
                "---+---+---\n" +
                String.format(" %s | %s | %s\n", stateToString(board[6]), stateToString(board[7]), stateToString(board[8]));
    }


    private String stateToString(CellState state) {
        if (state == CellState.COMPUTER) return "x";
        if (state == CellState.PLAYER) return "0";
        return " ";
    }
}
