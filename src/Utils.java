import java.util.*;

public class Utils extends Config {
    private String fieldLine;

    private boolean isCorrectChars(char c1, char c2) {
        return (c1 <= col[col.length - 1] && c1 >= col[0]) && (c2 <= col[col.length - 1] && c2 >= col[0]);
    }

    public String getFieldLine() {
        return fieldLine;
    }

    private boolean isCorrectNums(int num1, int num2) {
        return (num1 <= 10 && num1 >= 1) && (num2 <= 10 && num2 >= 1);
    }

    private String checkLengthOfShip(int num1, int num2, int reference) {
        return (Math.abs(num1 - num2) + 1) == reference ? "nums" : "";
    }

    private String checkLengthOfShip(char ch1, char ch2, int reference) {
        return (Math.abs(ch1 - ch2) + 1) == reference ? "chars" : "";
    }

    public String fieldLine(char ch1, char ch2, int num1, int num2, int ref) {
        boolean isChars = isCorrectChars(ch1, ch2);
        boolean isNums = isCorrectNums(num1, num2);

        if (isChars && isNums) {
            if (ch1 == ch2) {
                return checkLengthOfShip(num1, num2, ref);
            }

            if (num1 == num2) {
                return checkLengthOfShip(ch1, ch2, ref);
            }
        }

        return "";
    }


    public List<Cell> inputToCells(String input, int shipSize) throws ShipLengthException {
        List<Cell> list = new ArrayList<>();
        String[] parts = input.split(" ");

        if (parts.length != 2) {
            throw new ShipLengthException("Error!");
        }

        String[] firstLetters = parts[0].split("(?<=\\D)(?=\\d)");
        String[] secondLetters = parts[1].split("(?<=\\D)(?=\\d)");

        char firstChar = firstLetters[0].charAt(0);
        char secondChar = secondLetters[0].charAt(0);

        int firstNumber = Integer.parseInt(firstLetters[1]);
        int secondNumber = Integer.parseInt(secondLetters[1]);

        fieldLine = fieldLine(firstChar, secondChar, firstNumber, secondNumber, shipSize);

        if (!fieldLine.isEmpty()) {
            if (shipSize > 2) {
                int k = firstNumber < secondNumber ? 1 : -1;
                int j = firstChar < secondChar ? 1 : -1;
                for (int i = 1; i < shipSize - 1; i++) {
                    switch (fieldLine) {
                        case "nums": {
                            list.add(new Cell(firstChar, firstNumber + i * k));
                            break;
                        }
                        case "chars": {
                            list.add(new Cell((char) (firstChar + i * j), firstNumber));
                            break;
                        }
                    }
                }
            }
        } else {
            throw new ShipLengthException("Error!");
        }

        list.add(new Cell(firstChar, firstNumber));
        list.add(new Cell(secondChar, secondNumber));

        return list;
    }
}
