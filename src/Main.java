
import java.io.IOException;

public class Main {

    public static void main(String[] args) {

        // Check if a command was provided
        if (args.length == 0) {
            System.out.println("Error: No command provided.");
            return;
        }

        String command = args[0];

        try {

            // Determine which command to execute
            switch (command) {

                // Create a new index file
                case "create":

                    if (args.length != 2) {
                        System.out.println("Usage: create <filename>");
                        return;
                    }

                    IndexFile.create(args[1]);
                    break;

                // Insert a key and value
                case "insert":

                    if (args.length != 4) {
                        System.out.println(
                                "Usage: insert <filename> <key> <value>");
                        return;
                    }

                    // Convert arguments into integers
                    long key = Long.parseLong(args[2]);
                    long value = Long.parseLong(args[3]);

                    // Open the index file
                    try (IndexFile file = new IndexFile(args[1])) {

                        BTree tree = new BTree(file);

                        // Insert the key and value
                        tree.insert(key, value);

                        System.out.println(
                                "Key/value pair inserted successfully.");
                    }

                    break;

                // Search for a key
                case "search":
                    System.out.println("Search command selected.");
                    break;

                // Load data from a CSV file
                case "load":
                    System.out.println("Load command selected.");
                    break;

                // Print all key/value pairs
                case "print":
                    System.out.println("Print command selected.");
                    break;

                // Export data to a CSV file
                case "extract":
                    System.out.println("Extract command selected.");
                    break;

                // Handle invalid commands
                default:
                    System.out.println("Error: Invalid command.");
            }

        } catch (NumberFormatException e) {

            // Handle invalid numbers
            System.out.println("Error: Key and value must be integers.");

        } catch (IOException e) {

            // Handle file-related errors
            System.out.println("Error: " + e.getMessage());
        }
    }
}
