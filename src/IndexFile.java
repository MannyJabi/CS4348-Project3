
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;

public class IndexFile {

    // Constants for the index file
    public static final int BLOCK_SIZE = 512;
    public static final String MAGIC_NUMBER = "4348PRJ3";

    // Create a new index file
    public static void create(String filename) throws IOException {

        File file = new File(filename);

        // Prevent overwriting an existing file
        if (!file.createNewFile()) {
            throw new IOException("Index file already exists.");
        }

        // Open the file for reading and writing
        try (RandomAccessFile raf = new RandomAccessFile(file, "rw")) {

            // Set the file size to 512 bytes
            raf.setLength(BLOCK_SIZE);

            // Write the magic number
            raf.writeBytes(MAGIC_NUMBER);

            // Set the root ID to zero
            raf.writeLong(0);

            // Set the next available block ID to one
            raf.writeLong(1);
        }

        System.out.println("Index file created successfully.");
    }
}
