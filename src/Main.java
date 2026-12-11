
import java.io.IOException;

public class Main {

    public static void main(String[] args) {

        // Check if the user entered a command
        if (args.length == 0) {
            System.out.println("Error: No command provided.");
            return;
        }

        // Get the command
        String command = args[0];

        try {

            // Determine which command to execute
            switch (command) {

                // Create a new index file
                case "create":

                    // Check if a filename was provided
                    if (args.length != 2) {
                        System.out.println("Usage: create <filename>");
                        return;
                    }

                    IndexFile.create(args[1]);
                    break;

                // Insert a key and value
                case "insert":
                    System.out.println("Insert command selected.");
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

        } catch (IOException e) {

            // Display file-related errors
            System.out.println("Error: " + e.getMessage());
        }
    }
}
