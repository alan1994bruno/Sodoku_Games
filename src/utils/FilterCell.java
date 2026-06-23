package utils;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class FilterCell {
    private static final Pattern INPUT_PATTERN = Pattern.compile("^\\s*(\\d)\\s*,\\s*(\\d)\\s*;\\s*(\\d)\\s*,\\s*(true|false)\\s*$");

    private final int positionX;
    private final int positionY;
    private final int value;
    private final boolean positionFixedGame;

    public FilterCell(int positionX, int positionY, int value, boolean positionFixedGame) {
        this.positionX = positionX;
        this.positionY = positionY;
        this.value = value;
        this.positionFixedGame = positionFixedGame;
    }

    public static FilterCell fromString(String input) {
        if (input == null) return null;
        Matcher m = INPUT_PATTERN.matcher(input);
        if (!m.matches()) return null;

        int posX = Integer.parseInt(m.group(1));
        int posY = Integer.parseInt(m.group(2));
        int val  = Integer.parseInt(m.group(3));
        boolean fixed = Boolean.parseBoolean(m.group(4));

        return new FilterCell(posX, posY, val, fixed);
    }

    public int getPositionX() {
        return positionX;
    }

    public int getPositionY() {
        return positionY;
    }

    public int getValue() {
        return value;
    }

    public boolean isPositionFixedGame() {
        return positionFixedGame;
    }
}
