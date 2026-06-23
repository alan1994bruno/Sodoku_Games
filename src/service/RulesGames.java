package service;

import model.Cell;
import model.StatusGame;
import model.SudokuBoard;

import static model.StatusGame.*;

public class RulesGames {
    private final SudokuBoard sudokuBoard;

    public RulesGames(SudokuBoard sudokuBoard) {
        this.sudokuBoard = sudokuBoard;
    }

    public StatusGame verifyStatusGame() {
        int [] countCell  = countCorrect();
        System.out.println("Total fixo: "+sudokuBoard.getCountPositionFixedGame()+" celulas: "+countCell[0]+" "+countCell[1]);
        if(countCell[0]==81){
            return FINISH_GAME;
        }else if(countCell[1] == sudokuBoard.getCountPositionFixedGame()){
            return NO_START_GAME;
        }else{
            return GAME_INCORRECT;
        }
    }

    public int [] countCorrect() {
        int [] count = new int [2];
        Cell[][] cells = sudokuBoard.getCells();
        for (Cell[] row : cells) {
            for (Cell cell : row) {
                if (cell != null && cell.hasNumberCorrect()) count[0]++;
                if (cell != null && cell.hasCurrentNumber()) count[1]++;
            }
        }
        return count;
    }

    public void clearGame() {
        Cell[][] cells = sudokuBoard.getCells();
        for (Cell[] row : cells) {
            for (Cell cell : row) {
                if (cell != null) cell.cleanNumber();
            }
        }
    }
}
