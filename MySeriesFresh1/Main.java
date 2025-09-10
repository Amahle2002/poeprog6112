import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Series seriesApp = new Series(scanner);

        boolean running = true;
        while (running) {
            System.out.println("\n===== SERIES MANAGEMENT MENU =====");
            System.out.println("1. Capture a new series");
            System.out.println("2. Search for a series");
            System.out.println("3. Update series details");
            System.out.println("4. Delete a series");
            System.out.println("5. Series Report");
            System.out.println("6. Exit Application");
            System.out.print("Your choice: ");

            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    seriesApp.captureSeries();
                    break;
                case "2":
                    seriesApp.searchSeries();
                    break;
                case "3":
                    seriesApp.updateSeries();
                    break;
                case "4":
                    seriesApp.deleteSeries();
                    break;
                case "5":
                    seriesApp.seriesReport();
                    break;
                case "6":
                    seriesApp.exitSeriesApplication();
                    running = false;
                    break;
                default:
                    System.out.println("❌ Invalid choice. Please enter a number from 1–6.");
            }
        }

        scanner.close();
        System.out.println("Goodbye!");
    }
}
