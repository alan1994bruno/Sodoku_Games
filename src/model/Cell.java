package model;

public class Cell {
    private int currentNumber;
    private final int correctValue;
    private final boolean partOfInitial;

    public Cell(int correctValue, boolean partOfInitial) {
        this.correctValue = correctValue;
        this.partOfInitial = partOfInitial;
        this.currentNumber = partOfInitial ? correctValue : 0;
    }

    public int getCurrentNumber() {
        return currentNumber;
    }

    public void cleanNumber() {
        if (!partOfInitial) currentNumber = 0;
    }

    public boolean isPartOfTheInitialPuzzle() {
        return partOfInitial;
    }

    public boolean hasNumberCorrect() {
        return currentNumber != 0 && currentNumber == correctValue;
    }

    public boolean hasCurrentNumber() {
        return currentNumber != 0;
    }

    public void setCurrentNumber(int currentNumber) {
        if(currentNumber<0 || currentNumber>9 || partOfInitial){
            return;
        }
        this.currentNumber = currentNumber;
    }

    public int getCorrectValue() {
        return correctValue;
    }
}
