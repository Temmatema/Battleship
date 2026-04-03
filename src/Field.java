import java.util.*;

public class Field extends Config {
    String[][] field = new String[row.length][col.length];
    private final Map<Character, Integer> map = new HashMap<>(Map.of(
            'A', 0,
            'B', 1,
            'C', 2,
            'D', 3,
            'E', 4,
            'F', 5,
            'G', 6,
            'H', 7,
            'I', 8,
            'J', 9
    ));

    public void printField() {
        for (int i = 0; i < row.length; i++) {
            for (int j = 0; j < col.length; j++) {
                field[i][j] = "~";
            }
        }

        fieldOut();
    }

    private boolean isInBounds(int row, int col) {
        return row >= 0 && row < field.length && col >= 0 && col < field[0].length;
    }


    public void printFieldWithShips(Ship ship, String fieldLine) {
        List<Cell> cells = ship.getCells();

        for (Cell cell : cells) {
            int row = map.get(cell.getSymbol());
            int col = cell.getIndex() - 1;

            if (!isInBounds(row, col)) {
                throw new IllegalStateException("Вы вышли за границы поля!");
            }

            if (field[row][col].equals("0")) {
                throw new IllegalStateException("На этом месте уже стоит корабль!");
            }
        }

        if (hasAdjacentShip(cells)) {
            throw new IllegalStateException("Рядом уже есть корабль, нужна одна клетка отступа!");
        }

        for (Cell cell : cells) {
            field[map.get(cell.getSymbol())][cell.getIndex() - 1] = "0";
        }

        fieldOut();
    }

    private boolean hasAdjacentShip(List<Cell> cells) {
        record Point(int row, int col) {}
        Set<Point> ownCells = new HashSet<>();

        for (Cell cell : cells) {
            int r = map.get(cell.getSymbol());
            int c = cell.getIndex() - 1;
            ownCells.add(new Point(r, c));
        }

        for (Cell cell : cells) {
            int cellRow = map.get(cell.getSymbol());
            int cellCol = cell.getIndex() - 1;

            for (int dr = -1; dr <= 1; dr++) {
                for (int dc = -1; dc <= 1; dc++) {
                    if (dr == 0 && dc == 0) continue;

                    int newRow = cellRow + dr;
                    int newCol = cellCol + dc;

                    if (ownCells.contains(new Point(newRow, newCol))) continue;

                    if (isInBounds(newRow, newCol) && field[newRow][newCol].equals("0")) {
                        return true;
                    }
                }
            }
        }
        return false;
    }


    private void fieldOut() {
        System.out.print(" ");
        for (int j : row) {
            System.out.printf(" %d", j);
        }

        System.out.println();

        for (int i = 0; i < col.length; i++) {
            System.out.printf("%c", col[i]);
            for (int j = 0; j < field[i].length; j++) {
                System.out.printf(" %s", field[i][j]);
            }
            System.out.println();
        }
    }
}
