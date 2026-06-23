package view;

import controller.GameSodokuController;

import javax.swing.JPanel;
import javax.swing.JButton;
import javax.swing.JOptionPane;
import java.awt.FlowLayout;

public class PanelGame extends JPanel {

    // --- Constantes de Layout e Textos ---
    private static final int LAYOUT_H_GAP = 20;
    private static final int LAYOUT_V_GAP = 10;

    private static final String TITLE_INFO = "Informação";
    private static final String TITLE_ALERT = "Alerta";
    private static final String TITLE_ERROR = "Erro";

    private final JButton buttonReset = new JButton("Reiniciar jogo");
    private final JButton buttonCheck = new JButton("Verificar jogo");
    private final JButton buttonFinish = new JButton("Concluir");

    private final GameSodokuController controller;
    private final Runnable onClearBoardAction;
    private final Runnable onGameWonAction; // Delega o encerramento para o nível superior

    public PanelGame(GameSodokuController controller, Runnable onClearBoardAction, Runnable onGameWonAction) {
        super(new FlowLayout(FlowLayout.CENTER, LAYOUT_H_GAP, LAYOUT_V_GAP));

        this.controller = controller;
        this.onClearBoardAction = onClearBoardAction;
        this.onGameWonAction = onGameWonAction;

        setupActions();

        this.add(buttonReset);
        this.add(buttonCheck);
        this.add(buttonFinish);
    }

    private void setupActions() {
        buttonReset.addActionListener(e -> handleResetRequest());
        buttonCheck.addActionListener(e -> handleGameStatus(false));
        buttonFinish.addActionListener(e -> handleGameStatus(true));
    }

    private void handleResetRequest() {
        int opt = JOptionPane.showConfirmDialog(this, "Deseja limpar o jogo?", TITLE_ALERT, JOptionPane.YES_NO_OPTION);
        if (opt == JOptionPane.YES_OPTION) {
            controller.clearGame();
            onClearBoardAction.run();
        }
    }

    private void handleGameStatus(boolean isFinalSubmission) {
        switch (controller.getStatusGames()) {
            case FINISH_GAME -> processWinCondition(isFinalSubmission);
            case NO_START_GAME -> showMessage("O jogo não foi iniciado!", TITLE_INFO, JOptionPane.INFORMATION_MESSAGE);
            case GAME_INCORRECT -> processErrorCondition(isFinalSubmission);
        }
    }

    private void processWinCondition(boolean isFinalSubmission) {
        if (isFinalSubmission) {
            showMessage("Você venceu!", TITLE_INFO, JOptionPane.INFORMATION_MESSAGE);
            onGameWonAction.run(); // Avisa o Frame que o jogo foi vencido (sem usar System.exit aqui)
        } else {
            showMessage("O jogo está completo sem erros!", TITLE_INFO, JOptionPane.INFORMATION_MESSAGE);
        }
    }

    private void processErrorCondition(boolean isFinalSubmission) {
        String msg = isFinalSubmission ? "O jogo está inconsistente, tente novamente!" : "O jogo está inconsistente!";
        showMessage(msg, TITLE_ERROR, JOptionPane.ERROR_MESSAGE);
    }

    // Helper method para reduzir repetição de código da UI
    private void showMessage(String message, String title, int messageType) {
        JOptionPane.showMessageDialog(this, message, title, messageType);
    }
}