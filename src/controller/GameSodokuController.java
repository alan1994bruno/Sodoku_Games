package controller;

import model.Cell;
import model.StatusGame;
import model.SudokuBoard;
import service.RulesGames;
import utils.FilterCell;

public class GameSodokuController {
    private final SudokuBoard sudokuBoard;
    private final RulesGames rulesGames;

    public GameSodokuController() {
        this.sudokuBoard = new SudokuBoard();
        this.rulesGames= new RulesGames(sudokuBoard);
    }

    public Cell getCellAt(int row,int col) {
        return sudokuBoard.getCells()[row][col];
    }

    public void updateCellNumber(int row,int col, int value) {
        sudokuBoard.getCells()[row][col].setCurrentNumber(value);
    }

    public StatusGame getStatusGames() {
        return rulesGames.verifyStatusGame();
    }

    public void clearGame(){
        rulesGames.clearGame();
    }

    public void populateSudokuBoard(FilterCell c){
        sudokuBoard.populateSudokuBoard(c);
    }
}
