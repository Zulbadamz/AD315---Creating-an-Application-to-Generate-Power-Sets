import java.util.ArrayList;
import java.util.Scanner;

public class PowerSetGenerator {

    public static ArrayList<ArrayList<String>> generatePowerSet(String[] set) {
        ArrayList<ArrayList<String>> powerSet = new ArrayList<>();

        int totalSubsets = (int) Math.pow(2, set.length);

        for (int i = 0; i < totalSubsets; i++) {
            ArrayList<String> subset = new ArrayList<>();

            for (int j = 0; j < set.length; j++) {
                if ((i & (1 << j)) != 0) {
                    subset.add(set[j]);
                }
            }

            powerSet.add(subset);
        }

        return powerSet;
    }

    public static void displayPowerSet(ArrayList<ArrayList<String>> powerSet) {
        System.out.println("\nPower Set:");

        for (ArrayList<String> subset : powerSet) {
            System.out.println(subset);
        }

        System.out.println("\nTotal subsets: " + powerSet.size());
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Power Set Generator ===");
        System.out.print("Enter set elements separated by commas: ");

        String input = scanner.nextLine();

        if (input.trim().isEmpty()) {
            System.out.println("Power Set:");
            System.out.println("[]");
            System.out.println("Total subsets: 1");
            scanner.close();
            return;
        }

        String[] set = input.split(",");

        for (int i = 0; i < set.length; i++) {
            set[i] = set[i].trim();
        }

        ArrayList<ArrayList<String>> powerSet = generatePowerSet(set);
        displayPowerSet(powerSet);

        scanner.close();
    }
}