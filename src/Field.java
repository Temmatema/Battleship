public class Field extends Config {
    String[][] field = new String[row.length][col.length];

    public void printField() {
        for (int i = 0; i < row.length; i++) {
            for (int j = 0; j < col.length; j++) {
                field[i][j] = "~";
            }
        }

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
