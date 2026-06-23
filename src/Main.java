import controller.GameSodokuController;
import model.SudokuBoard;
import utils.FilterCell;
import view.SudokuFrame;


import java.util.Arrays;
import javax.swing.SwingUtilities;


public class Main {

    public static void main(String[] args){
        GameSodokuController gameSodokuController=new GameSodokuController();
        Arrays.stream(args)
                .map(FilterCell::fromString)
                .forEach(gameSodokuController::populateSudokuBoard);

        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                SudokuFrame frame = new SudokuFrame(gameSodokuController);
                frame.setVisible(true);
            }
        });


    }

}
