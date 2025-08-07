import java.util.Scanner;

public class FoodSorter {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("🍽️ Welcome to the Favorite Foods Sorter!");
        System.out.print("How many favorite foods do you want to enter? ");
        int n = sc.nextInt();
        sc.nextLine(); // Consume newline

        String[] foods = new String[n];

        // Read food names from user
        for (int i = 0; i < n; i++) {
            System.out.print("Enter food " + (i + 1) + ": ");
            foods[i] = sc.nextLine();
        }

        System.out.println("\n🍽️ Original Order:");
        printArray(foods);

        // Bubble Sort by string length
        for (int i = 0; i < foods.length - 1; i++) {
            for (int j = 0; j < foods.length - 1 - i; j++) {
                if (foods[j].length() > foods[j + 1].length()) {
                    String temp = foods[j];
                    foods[j] = foods[j + 1];
                    foods[j + 1] = temp;
                }
            }
        }

        System.out.println("\n🍽️ Sorted by Length:");
        printArray(foods);
    }

    // Helper method to print the array
    public static void printArray(String[] arr) {
        for (String item : arr) {
            System.out.print(item + " ");
        }
        System.out.println();
    }
}
