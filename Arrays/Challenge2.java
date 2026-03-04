import java.util.ArrayList;
import java.util.Scanner;

public class Challenge2 {
    public static void main(String[] args) {

        ArrayList<String> groceries = new ArrayList<>();
        groceries.add("Milk");
        groceries.add("Eggs");
        groceries.add("Bread");

        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter grocery items (type 'exit' to stop):");

        while (true) {
            String item = scanner.nextLine();

            if (item.equalsIgnoreCase("exit")) {
                break;
            }

            if (groceries.contains(item)) {
                System.out.println("Index: " + groceries.indexOf(item));
            } else {
                System.out.println("Not Found. Adding to list.");
                groceries.add(item);
            }
        }

        System.out.println("Final Grocery List: " + groceries);
        scanner.close();
    }
}