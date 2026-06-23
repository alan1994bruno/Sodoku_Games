package view;

import utils.SingleDigitFilter;

import javax.swing.*;
import javax.swing.border.MatteBorder;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.text.AbstractDocument;
import javax.swing.text.DocumentFilter;
import java.awt.Font;
import java.awt.Color;
import java.util.function.Consumer;

public class InputTextField extends JTextField {
    private final int row, column;


    public InputTextField(int row, int column) {
        super.setHorizontalAlignment(SwingConstants.CENTER);
        super.setFont(new Font("SansSerif", Font.BOLD, 28));
        DocumentFilter filter = new SingleDigitFilter();
        ((AbstractDocument) this.getDocument()).setDocumentFilter(filter);
        this.row = row;
        this.column = column;
    }

    public void setBorder() {
        int top = (row % 3 == 0) ? 3 : 1;
        int left = (column % 3 == 0) ? 3 : 1;
        int bottom = (row == 8) ? 3 : 1;
        int right = (column == 8) ? 3 : 1;
        this.setBorder(new MatteBorder(top, left, bottom, right, Color.BLACK));
    }


    public void setOnNumberChangeListener(Consumer<Integer> onNumberChanged) {

        this.getDocument().addDocumentListener(new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) {

                String currentInput = getText().trim();

                if (currentInput.matches("\\d+")) {

                    onNumberChanged.accept(Integer.parseInt(currentInput));
                }
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                onNumberChanged.accept(0);
            }

            @Override
            public void changedUpdate(DocumentEvent e) {

            }
        });
    }

    public void inputFixedGame(int currentNumber) {
        this.setText(String.valueOf(currentNumber));
        this.setEditable(false);
        this.setBackground(new Color(230, 230, 230));
    }
}