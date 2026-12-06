import java.io.*;
import java.util.Scanner;
import java.util.TreeMap;

class Drama {
    double rating;
    String status;

    Drama(double rating, String status) {
        this.rating = rating;
        this.status = status;
    }

    @Override
    public String toString() {
        return rating + "/10 [" + status + "]";
    }
}

public class KDramaTracker {
    static final String FILE_NAME = "dramas.txt";

    // Loads saved dramas from dramas.txt when the app starts
    static void loadWatchlist(TreeMap<String, Drama> watchlist) {
        File file = new File(FILE_NAME);
        if (!file.exists()) {
            watchlist.put("Hidden Love", new Drama(10.0, "Completed"));
            watchlist.put("First Frost", new Drama(9.5, "Completed"));
            return;
        }
        try (Scanner fileScanner = new Scanner(file)) {
            while (fileScanner.hasNextLine()) {
                String[] parts = fileScanner.nextLine().split("\\|");
                if (parts.length == 3) {
                    watchlist.put(parts[0], new Drama(Double.parseDouble(parts[1]), parts[2]));
                }
            }
        } catch (Exception e) {
            System.out.println("Error loading file: " + e.getMessage());
        }
    }

    // Saves all dramas into dramas.txt whenever you add/update/delete
    static void saveWatchlist(TreeMap<String, Drama> watchlist) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(FILE_NAME))) {
            for (String title : watchlist.keySet()) {
                Drama d = watchlist.get(title);
                writer.println(title + "|" + d.rating + "|" + d.status);
            }
        } catch (Exception e) {
            System.out.println("Error saving file: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        TreeMap<String, Drama> watchlist = new TreeMap<>();
        loadWatchlist(watchlist);

        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- Shishuuu's K-Drama Watchlist ---");
            System.out.println("1. View Watchlist (A-Z)");
            System.out.println("2. Add or Update a Drama");
            System.out.println("3. Delete a Drama");
            System.out.println("4. Exit");
            System.out.print("Choose an option: ");

            int choice = sc.nextInt();
            sc.nextLine(); // sweeps away leftover Enter key!

            if (choice == 1) {
                for (String title : watchlist.keySet()) {
                    System.out.println(title + " -> " + watchlist.get(title));
                }
            } else if (choice == 2) {
                System.out.print("Enter drama name: ");
                String name = sc.nextLine();
                System.out.print("Enter rating (out of 10): ");
                double rating = sc.nextDouble();
                sc.nextLine(); // sweeps away Enter key after double!
                System.out.print("Enter status (Completed/Watching): ");
                String status = sc.nextLine();

                watchlist.put(name, new Drama(rating, status));
                saveWatchlist(watchlist);
                System.out.println("Saved " + name + " permanently!");
            } else if (choice == 3) {
                System.out.print("Enter drama name to delete: ");
                String name = sc.nextLine();
                if (watchlist.remove(name) != null) {
                    saveWatchlist(watchlist);
                    System.out.println("Removed " + name + "!");
                } else {
                    System.out.println("Drama not found!");
                }
            } else if (choice == 4) {
                System.out.println("Bye Shishuuu! Keep grinding ✨");
                break;
            } else {
                System.out.println("Invalid choice!");
            }
        }
        sc.close();
    }
}