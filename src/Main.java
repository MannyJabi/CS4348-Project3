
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

                // Load command
                case "load":

                    System.out.println("Load command selected.");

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
}
