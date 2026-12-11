
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;

public class IndexFile implements AutoCloseable {

    // Index file constants
    public static final int BLOCK_SIZE = 512;
    public static final String MAGIC_NUMBER = "4348PRJ3";

    // File and header information
    private RandomAccessFile raf;
    private long rootId;
    private long nextBlockId;

    // Create a new index file
    public static void create(String filename) throws IOException {

        File file = new File(filename);

        // Prevent overwriting an existing file
        if (!file.createNewFile()) {
            throw new IOException("Index file already exists.");
        }

        try (RandomAccessFile raf
                = new RandomAccessFile(file, "rw")) {

            // Initialize the header block
            raf.write(new byte[BLOCK_SIZE]);
            raf.seek(0);

            // Write the header information
            raf.writeBytes(MAGIC_NUMBER);
            raf.writeLong(0);
            raf.writeLong(1);
        }

        System.out.println("Index file created successfully.");
    }

    // Open an existing index file
    public IndexFile(String filename) throws IOException {

        File file = new File(filename);

        // Check if the file exists
        if (!file.isFile()) {
            throw new IOException("Index file does not exist.");
        }

        raf = new RandomAccessFile(file, "rw");

        try {

            // Check the file size
            if (raf.length() < BLOCK_SIZE
                    || raf.length() % BLOCK_SIZE != 0) {
                throw new IOException("Invalid index file.");
            }

            // Read and validate the magic number
            byte[] magic = new byte[8];
            raf.readFully(magic);

            if (!MAGIC_NUMBER.equals(
                    new String(magic,
                            java.nio.charset.StandardCharsets.US_ASCII))) {
                throw new IOException("Invalid index file.");
            }

            // Read the header information
            rootId = raf.readLong();
            nextBlockId = raf.readLong();

            // Validate the header block IDs
            if (nextBlockId != raf.length() / BLOCK_SIZE
                    || rootId < 0 || rootId >= nextBlockId) {
                throw new IOException("Invalid index file header.");
            }

        } catch (IOException e) {
            raf.close();
            throw e;
        }
    }

    // Return the root block ID
    public long getRootId() {
        return rootId;
    }

    // Update the root block ID
    public void setRootId(long rootId) throws IOException {
        this.rootId = rootId;
        writeHeader();
    }

    // Save the updated header
    private void writeHeader() throws IOException {

        raf.seek(8);
        raf.writeLong(rootId);
        raf.writeLong(nextBlockId);
    }

    // Allocate space for a new node
    public long allocateBlock() throws IOException {

        long blockId = nextBlockId;

        // Append an empty block to the file
        raf.seek(blockId * BLOCK_SIZE);
        raf.write(new byte[BLOCK_SIZE]);

        nextBlockId++;
        writeHeader();

        return blockId;
    }

    // Read a node from the index file
    public BTreeNode readNode(long blockId) throws IOException {

        // Check for an invalid block ID
        if (blockId <= 0 || blockId >= nextBlockId) {
            throw new IOException("Invalid block ID.");
        }

        // Move to the node's location
        raf.seek(blockId * BLOCK_SIZE);

        long storedId = raf.readLong();
        long parentId = raf.readLong();
        long count = raf.readLong();

        // Validate the node information
        if (storedId != blockId
                || count < 0 || count > BTreeNode.MAX_KEYS) {
            throw new IOException("Invalid node.");
        }

        BTreeNode node = new BTreeNode(storedId, parentId);
        node.numKeys = (int) count;

        // Read the keys
        for (int i = 0; i < BTreeNode.MAX_KEYS; i++) {
            node.keys[i] = raf.readLong();
        }

        // Read the values
        for (int i = 0; i < BTreeNode.MAX_KEYS; i++) {
            node.values[i] = raf.readLong();
        }

        // Read the child pointers
        for (int i = 0; i < BTreeNode.MAX_CHILDREN; i++) {
            node.children[i] = raf.readLong();
        }

        return node;
    }

    // Write a node to the index file
    public void writeNode(BTreeNode node) throws IOException {

        if (node.blockId <= 0
                || node.blockId >= nextBlockId) {
            throw new IOException("Invalid block ID.");
        }

        // Move to the node's location
        raf.seek(node.blockId * BLOCK_SIZE);

        // Write the node information
        raf.writeLong(node.blockId);
        raf.writeLong(node.parentId);
        raf.writeLong(node.numKeys);

        // Write the keys
        for (long key : node.keys) {
            raf.writeLong(key);
        }

        // Write the values
        for (long value : node.values) {
            raf.writeLong(value);
        }

        // Write the child pointers
        for (long child : node.children) {
            raf.writeLong(child);
        }

        // Fill the remaining 24 bytes
        raf.write(new byte[24]);
    }

    // Close the index file
    @Override
    public void close() throws IOException {
        raf.close();
    }
}
