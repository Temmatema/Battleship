public class Cell {
    private final char symbol;
    private final int index;

    public Cell(char symbol, int index) {
        this.index = index;
        this.symbol = symbol;
    }

    public char getSymbol() {
        return symbol;
    }

    public int getIndex() {
        return index;
    }
}
