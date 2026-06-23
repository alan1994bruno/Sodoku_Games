package utils;

import javax.swing.text.AttributeSet;
import javax.swing.text.BadLocationException;
import javax.swing.text.DocumentFilter;

public class SingleDigitFilter extends DocumentFilter {
    @Override
    public void insertString(FilterBypass fb, int offs, String str, AttributeSet a) throws BadLocationException {
        if (isValid(str) && fb.getDocument().getLength() + str.length() <= 1) super.insertString(fb, offs, str, a);
    }

    @Override
    public void replace(FilterBypass fb, int offs, int len, String str, AttributeSet a) throws BadLocationException {
        if (str == null) {
            super.replace(fb, offs, len, str, a);
            return;
        }
        if (str.isEmpty() || (isValid(str) && fb.getDocument().getLength() - len + str.length() <= 1))
            super.replace(fb, offs, len, str, a);
    }

    private boolean isValid(String s) {
        return s.matches("[1-9]");
    }
}