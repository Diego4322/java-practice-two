import java.util.ArrayList;
import java.util.Scanner;

public class GuestListChallenge {
    public static void main(String[] args) {

        ArrayList<String> guests = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter guest names (type 'exit' to stop):");

        while (true) {
            String name = scanner.nextLine();

            if (name.equalsIgnoreCase("exit")) {
                break;
            }

            if (guests.contains(name)) {
                System.out.println("This person is invited!");
            } else {
                guests.add(name);
                System.out.println(name + " added to the guest list.");
            }
        }

        System.out.println("Final Guest List: " + guests);
        scanner.close();
    }
}