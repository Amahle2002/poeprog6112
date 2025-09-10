import java.util.ArrayList;
import java.util.Scanner;

public class Series {
    private ArrayList<SeriesModel> seriesList = new ArrayList<>();
    private Scanner scanner;

    public Series(Scanner scanner) {
        this.scanner = scanner;
    }

    // ✅ Test helper: Add a series directly (for SeriesTest.java)
    public void addSeries(SeriesModel model) {
        seriesList.add(model);
    }

    // ✅ Test helper: Get all series (for assertions in SeriesTest.java)
    public ArrayList<SeriesModel> getSeriesList() {
        return seriesList;
    }

    public void captureSeries() {
        boolean adding = true;
        while (adding) {
            System.out.print("Enter series ID: ");
            String id = scanner.nextLine().trim();

            System.out.print("Enter series name: ");
            String name = scanner.nextLine().trim();

            int age = 0;
            while (true) {
                System.out.print("Enter age restriction: ");
                try {
                    age = Integer.parseInt(scanner.nextLine().trim());
                    if (age <= 0) {
                        System.out.println("❌ Age must be greater than 0.");
                    } else break;
                } catch (NumberFormatException e) {
                    System.out.println("❌ Please enter a valid number.");
                }
            }

            int episodes = 0;
            while (true) {
                System.out.print("Enter number of episodes: ");
                try {
                    episodes = Integer.parseInt(scanner.nextLine().trim());
                    if (episodes <= 0) {
                        System.out.println("❌ Episodes must be greater than 0.");
                    } else break;
                } catch (NumberFormatException e) {
                    System.out.println("❌ Please enter a valid number.");
                }
            }

            SeriesModel series = new SeriesModel(id, name, age, episodes);
            seriesList.add(series);
            System.out.println("✅ Series '" + name + "' added successfully!");

            System.out.print("Add another series? (Y/N): ");
            String resp = scanner.nextLine().trim();
            if (!resp.equalsIgnoreCase("Y")) adding = false;
        }
    }

    public void searchSeries() {
        System.out.print("Enter series ID to search: ");
        String searchId = scanner.nextLine().trim();
        for (SeriesModel s : seriesList) {
            if (s.seriesId.equals(searchId)) {
                System.out.println("\nSeries found:");
                s.displaySeriesInfo();
                return;
            }
        }
        System.out.println("❌ No series found with ID: " + searchId);
    }

    public void updateSeries() {
        System.out.print("Enter the series ID to update: ");
        String id = scanner.nextLine().trim();
        SeriesModel found = null;
        for (SeriesModel s : seriesList) {
            if (s.seriesId.equals(id)) {
                found = s;
                break;
            }
        }
        if (found == null) {
            System.out.println("❌ No series found with ID: " + id);
            return;
        }

        System.out.print("Enter new name (or press Enter to keep '" + found.seriesName + "'): ");
        String newName = scanner.nextLine().trim();
        if (!newName.isEmpty()) found.seriesName = newName;

        while (true) {
            System.out.print("Enter new age restriction (current: " + found.seriesAge + "): ");
            String input = scanner.nextLine().trim();
            if (input.isEmpty()) break;
            try {
                int newAge = Integer.parseInt(input);
                if (newAge > 0) {
                    found.seriesAge = newAge;
                    break;
                } else {
                    System.out.println("❌ Age must be greater than 0.");
                }
            } catch (NumberFormatException e) {
                System.out.println("❌ Please enter a valid number.");
            }
        }

        while (true) {
            System.out.print("Enter new number of episodes (current: " + found.seriesNumberOfEpisodes + "): ");
            String input = scanner.nextLine().trim();
            if (input.isEmpty()) break;
            try {
                int newEp = Integer.parseInt(input);
                if (newEp > 0) {
                    found.seriesNumberOfEpisodes = newEp;
                    break;
                } else {
                    System.out.println("❌ Episodes must be greater than 0.");
                }
            } catch (NumberFormatException e) {
                System.out.println("❌ Please enter a valid number.");
            }
        }

        System.out.println("✅ Series updated successfully!");
    }

    public void deleteSeries() {
        System.out.print("Enter series ID to delete: ");
        String id = scanner.nextLine().trim();
        SeriesModel found = null;
        for (SeriesModel s : seriesList) {
            if (s.seriesId.equals(id)) {
                found = s;
                break;
            }
        }
        if (found == null) {
            System.out.println("❌ No series found with ID: " + id);
            return;
        }

        System.out.print("Are you sure you want to delete '" + found.seriesName + "'? (Y/N): ");
        String confirm = scanner.nextLine().trim();
        if (confirm.equalsIgnoreCase("Y")) {
            seriesList.remove(found);
            System.out.println("✅ Series deleted successfully!");
        } else {
            System.out.println("Deletion cancelled.");
        }
    }

    public void seriesReport() {
        if (seriesList.isEmpty()) {
            System.out.println("❌ No series available.");
            return;
        }
        System.out.println("\n========== SERIES REPORT - 2025 ==========");
        System.out.printf("%-12s %-30s %-15s %-20s%n", "Series ID", "Series Name", "Age Restriction", "Number Episodes");
        System.out.println("-------------------------------------------------------------------------------");
        for (SeriesModel s : seriesList) {
            System.out.printf("%-12s %-30s %-15d %-20d%n",
                    s.seriesId, s.seriesName, s.seriesAge, s.seriesNumberOfEpisodes);
        }
        System.out.println("==========================================\n");
    }

    public void exitSeriesApplication() {
        System.out.println("Exiting application...");
    }
}
