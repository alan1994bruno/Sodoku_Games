package model;

import utils.FilterCell;

public class SudokuBoard {
    private final Cell[][] cells;
    private int countPositionFixedGame=0;

    public SudokuBoard() {
        cells = new Cell[9][9];
    }

    public Cell[][] getCells() {
        return cells;
    }

    public void populateSudokuBoard(FilterCell c) {
        int col = c.getPositionX();
        int row = c.getPositionY();
        if (row < 0 || row > 8 || col < 0 || col > 8) return;
        if (cells[row][col] == null) {
            cells[row][col] = new Cell(c.getValue(), c.isPositionFixedGame());
            if(c.isPositionFixedGame()){
                countPositionFixedGame++;
            }
        }
    }

    public int getCountPositionFixedGame() {
        return countPositionFixedGame;
    }
}
