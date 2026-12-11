
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;

public class Main {

    public static void main(String[] args) {

        if (args.length == 0) {
            System.out.println("Error: No command provided.");
            return;
        }

        String command = args[0];

        try {

            switch (command) {

                // Create an index file
                case "create":

                    if (args.length != 2) {
                        System.out.println("Usage: create <filename>");
                        return;
                    }

                    IndexFile.create(args[1]);

                    break;

                // Insert a key/value pair
                case "insert":

                    if (args.length != 4) {
                        System.out.println(
                                "Usage: insert <filename> <key> <value>");
                        return;
                    }

                    long key = Long.parseLong(args[2]);
                    long value = Long.parseLong(args[3]);

                    try (IndexFile file = new IndexFile(args[1])) {

                        BTree tree = new BTree(file);

                        tree.insert(key, value);

                        System.out.println(
                                "Key/value pair inserted successfully.");
                    }

                    break;

                // Search for a key
                case "search":

                    if (args.length != 3) {
                        System.out.println(
                                "Usage: search <filename> <key>");
                        return;
                    }

                    long searchKey = Long.parseLong(args[2]);

                    try (IndexFile file = new IndexFile(args[1])) {

                        BTree tree = new BTree(file);

                        Long result = tree.search(searchKey);

                        if (result == null) {
                            System.out.println("Error: Key not found.");
                        } else {
                            System.out.println(searchKey + "," + result);
                        }
                    }

                    break;

                // Load key/value pairs from a CSV file
                case "load":

                    if (args.length != 3) {
                        System.out.println(
                                "Usage: load <filename> <csvfile>");
                        return;
                    }

                    loadCSV(args[1], args[2]);

                    break;

                // Print command
                case "print":

                    System.out.println("Print command selected.");

                    break;

                // Extract command
                case "extract":

                    System.out.println("Extract command selected.");

                    break;

                default:

                    System.out.println("Error: Invalid command.");
            }

        } catch (NumberFormatException e) {

            System.out.println("Error: Key and value must be integers.");

        } catch (IOException e) {

            System.out.println("Error: " + e.getMessage());
        }
    }

    // Read and insert key/value pairs from a CSV file
    private static void loadCSV(String indexName, String csvName)
            throws IOException {

        File csvFile = new File(csvName);

        if (!csvFile.isFile()) {
            throw new IOException("CSV file does not exist.");
        }

        try (IndexFile file = new IndexFile(indexName); BufferedReader reader
                = new BufferedReader(new FileReader(csvFile))) {

            BTree tree = new BTree(file);

            String line;
            int count = 0;
            int lineNumber = 0;

            // Read the CSV file one line at a time
            while ((line = reader.readLine()) != null) {

                lineNumber++;

                line = line.trim();

                // Skip empty lines
                if (line.isEmpty()) {
                    continue;
                }

                String[] parts = line.split(",", -1);

                // Check CSV format
                if (parts.length != 2) {
                    throw new IOException(
                            "Invalid CSV format at line " + lineNumber);
                }

                long key;
                long value;

                try {

                    key = Long.parseLong(parts[0].trim());
                    value = Long.parseLong(parts[1].trim());

                } catch (NumberFormatException e) {

                    throw new IOException(
                            "Invalid integer at line " + lineNumber);
                }

                tree.insert(key, value);

                count++;
            }

            System.out.println(
                    count + " key/value pairs loaded successfully.");
        }
    }
}
