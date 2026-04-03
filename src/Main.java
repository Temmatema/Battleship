import java.util.*;

public class Main {
    public static void main(String[] args) throws ShipLengthException {
        Scanner sc = new Scanner(System.in);
        Utils utils = new Utils();
        Field field = new Field();
        List<Ship> ships = new ArrayList<>();

        Map<String, Integer> nameShips = new LinkedHashMap<>();

        nameShips.put("Aircraft Carrier", 5);
        nameShips.put("Battleship", 4);
        nameShips.put("Submarine", 3);
        nameShips.put("Cruiser", 3);
        nameShips.put("Destroyer", 2);

        field.printField();

        for(Map.Entry<String, Integer> entry : nameShips.entrySet()) {
            System.out.printf("Enter the coordinates of the %s (%d cells):%n", entry.getKey(), entry.getValue());
            while (true) {
                try {
                    String input = sc.nextLine();
                    List<Cell> cells = utils.inputToCells(input, entry.getValue());
                    Ship ship = new Ship(entry.getKey(), cells);
                    field.printFieldWithShips(ship, utils.getFieldLine());
                    ships.add(ship);
                    break;
                } catch (Exception e) {
                    System.out.println("Error: " + e.getMessage() + " Try again:");
                }
            }
        }

        sc.close();
    }
}
