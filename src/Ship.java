import java.util.List;

public class Ship {
    private final String name;
    private final List<Cell> cells;

    public Ship(String name, List<Cell> cells) {
        this.cells = cells;
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public List<Cell> getCells() {
        return cells;
    }
}
