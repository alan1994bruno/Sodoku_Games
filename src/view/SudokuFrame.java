package view;

import controller.GameSodokuController;
import model.Cell;

import javax.swing.JTextField;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.BorderFactory;
import java.awt.BorderLayout;
import java.awt.GridLayout;

public final class SudokuFrame extends JFrame {
    private static final int BOARD_SIZE = 9;
    private static final int WINDOW_SIZE = 800;
    private static final int GRID_PADDING = 10;
    private static final int CELL_GAP = 2;

    private final InputTextField[][] cellFields = new InputTextField[BOARD_SIZE][BOARD_SIZE];
    private final GameSodokuController controller;

    public SudokuFrame(GameSodokuController controller) {
        this.controller = controller;
        setupWindow();
        assembleLayout();
    }

    private void setupWindow() {
        setTitle("Sudoku");
        setSize(WINDOW_SIZE, WINDOW_SIZE);
        setResizable(false);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
    }

    private void assembleLayout() {
        add(createBoardPanel(), BorderLayout.CENTER);

        // Conexão perfeita com o PanelGame: passamos a ação de limpar e a ação de encerrar o sistema
        PanelGame panelGame = new PanelGame(controller, this::clearUserEntries, () -> System.exit(0));
        add(panelGame, BorderLayout.SOUTH);
    }

    private JPanel createBoardPanel() {
        JPanel grid = new JPanel(new GridLayout(BOARD_SIZE, BOARD_SIZE, CELL_GAP, CELL_GAP));
        grid.setBorder(BorderFactory.createEmptyBorder(GRID_PADDING, GRID_PADDING, GRID_PADDING, GRID_PADDING));

        for (int row = 0; row < BOARD_SIZE; row++) {
            for (int col = 0; col < BOARD_SIZE; col++) {
                grid.add(initializeCellField(row, col));
            }
        }

        return grid;
    }

    private InputTextField initializeCellField(int row, int col) {
        InputTextField inputField = new InputTextField(row, col);
        inputField.setBorder();
        cellFields[row][col] = inputField;

        Cell cell = controller.getCellAt(row, col);
        applyCellState(inputField, cell, row, col);

        return inputField;
    }

    private void applyCellState(InputTextField inputField, Cell cell, int row, int col) {
        if (cell == null) {
            return;
        }

        if (cell.isPartOfTheInitialPuzzle()) {
            inputField.inputFixedGame(cell.getCurrentNumber());
        } else {
            inputField.setOnNumberChangeListener(value -> controller.updateCellNumber(row, col, value));
        }
    }

    public void clearUserEntries() {
        for (int row = 0; row < BOARD_SIZE; row++) {
            for (int col = 0; col < BOARD_SIZE; col++) {
                clearIfEditable(cellFields[row][col]);
            }
        }
    }

    private void clearIfEditable(JTextField inputField) {
        if (inputField != null && inputField.isEditable()) {
            inputField.setText("");
        }
    }
}