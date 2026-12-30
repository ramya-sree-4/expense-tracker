import java.util.ArrayList;
import java.util.Scanner;

public class ExpenseTracker {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        ArrayList<String> names = new ArrayList<>();
        ArrayList<Double> amounts = new ArrayList<>();

        while (true) {
            System.out.println("\n1. Add  2. List  3. Total  4. Exit");
            System.out.print("Choose: ");
            if (!input.hasNextLine()) break;
            String choice = input.nextLine().trim();

            if (choice.equals("1")) {
                System.out.print("Expense name: ");
                String name = input.nextLine().trim();
                System.out.print("Amount: ");
                try {
                    double amount = Double.parseDouble(input.nextLine().trim());
                    if (amount <= 0) {
                        System.out.println("Amount must be more than 0.");
                        continue;
                    }
                    names.add(name);
                    amounts.add(amount);
                    System.out.println("Added!");
                } catch (NumberFormatException e) {
                    System.out.println("Please type a number.");
                }
            } else if (choice.equals("2")) {
                if (names.isEmpty()) System.out.println("No expenses yet.");
                for (int i = 0; i < names.size(); i++) {
                    System.out.println((i + 1) + ". " + names.get(i) + " - Rs. " + amounts.get(i));
                }
            } else if (choice.equals("3")) {
                double total = 0;
                for (double a : amounts) total += a;
                System.out.printf("Total: Rs. %.2f%n", total);
            } else if (choice.equals("4")) {
                break;
            } else {
                System.out.println("Please choose 1 to 4.");
            }
        }
        input.close();
    }
}
