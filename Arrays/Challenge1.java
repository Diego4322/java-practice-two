import java.util.ArrayList;
import java.util.Random;

public class Challenge1 {
    public static void main(String[] args) {

        // Create an ArrayList with 10 random numbers
        ArrayList<Integer> numbers = new ArrayList<>();
        Random rand = new Random();

        for (int i = 0; i < 10; i++) {
            numbers.add(rand.nextInt(100)); // this onyl has numbers betwen 0-99
        }

        System.out.println("Original List: " + numbers);

        // Remove all odd numbers
        numbers.removeIf(n -> n % 2 != 0);

        System.out.println("Even Numbers Only: " + numbers);
    }
}