
import java.io.IOException;
import java.io.Writer;

public class BTree {

    private final IndexFile file;
    private static final int DEGREE = 10;

    public BTree(IndexFile file) {
        this.file = file;
    }

    // Insert a key/value pair
    public void insert(long key, long value) throws IOException {

        long rootId = file.getRootId();

        // Create root if the tree is empty
        if (rootId == 0) {

            long blockId = file.allocateBlock();

            BTreeNode root = new BTreeNode(blockId, 0);

            root.keys[0] = key;
            root.values[0] = value;
            root.numKeys = 1;

            file.writeNode(root);
            file.setRootId(blockId);

            return;
        }

        prepareRoot(rootId);

        long currentId = file.getRootId();

        while (true) {

            BTreeNode current = file.readNode(currentId);

            int i = 0;

            while (i < current.numKeys && key > current.keys[i]) {
                i++;
            }

            // Update an existing key
            if (i < current.numKeys && key == current.keys[i]) {

                current.values[i] = value;
                file.writeNode(current);

                return;
            }

            // Insert into a leaf node
            if (current.isLeaf()) {

                for (int j = current.numKeys; j > i; j--) {

                    current.keys[j] = current.keys[j - 1];
                    current.values[j] = current.values[j - 1];
                }

                current.keys[i] = key;
                current.values[i] = value;
                current.numKeys++;

                file.writeNode(current);

                return;
            }

            BTreeNode child = file.readNode(current.children[i]);

            // Split a full child
            if (child.isFull()) {

                long rightId = splitChild(current, i, child);

                child = null;

                updateChildParents(rightId);

                if (key == current.keys[i]) {

                    current.values[i] = value;
                    file.writeNode(current);

                    return;
                }

                if (key > current.keys[i]) {
                    i++;
                }
            }

            currentId = current.children[i];

            child = null;
            current = null;
        }
    }

    // Split the root if it is full
    private void prepareRoot(long rootId) throws IOException {

        BTreeNode root = file.readNode(rootId);

        if (!root.isFull()) {
            return;
        }

        long newRootId = file.allocateBlock();

        BTreeNode newRoot = new BTreeNode(newRootId, 0);

        newRoot.children[0] = root.blockId;

        root.parentId = newRootId;

        long rightId = splitChild(newRoot, 0, root);

        file.setRootId(newRootId);

        root = null;
        newRoot = null;

        updateChildParents(rightId);
    }

    // Split a full child node
    private long splitChild(BTreeNode parent, int index,
            BTreeNode child) throws IOException {

        long rightId = file.allocateBlock();

        BTreeNode right = new BTreeNode(rightId, parent.blockId);

        right.numKeys = DEGREE - 1;

        long middleKey = child.keys[DEGREE - 1];
        long middleValue = child.values[DEGREE - 1];

        // Move keys and values to the right node
        for (int j = 0; j < DEGREE - 1; j++) {

            right.keys[j] = child.keys[j + DEGREE];
            right.values[j] = child.values[j + DEGREE];
        }

        // Move child pointers
        if (!child.isLeaf()) {

            for (int j = 0; j < DEGREE; j++) {

                right.children[j] = child.children[j + DEGREE];
                child.children[j + DEGREE] = 0;
            }
        }

        // Clear moved keys and values
        for (int j = DEGREE - 1; j < BTreeNode.MAX_KEYS; j++) {

            child.keys[j] = 0;
            child.values[j] = 0;
        }

        child.numKeys = DEGREE - 1;

        // Shift parent child pointers
        for (int j = parent.numKeys; j > index; j--) {

            parent.children[j + 1] = parent.children[j];
        }

        parent.children[index + 1] = rightId;

        // Shift parent keys and values
        for (int j = parent.numKeys; j > index; j--) {

            parent.keys[j] = parent.keys[j - 1];
            parent.values[j] = parent.values[j - 1];
        }

        // Promote the middle key
        parent.keys[index] = middleKey;
        parent.values[index] = middleValue;
        parent.numKeys++;

        file.writeNode(child);
        file.writeNode(right);
        file.writeNode(parent);

        return rightId;
    }

    // Update parent IDs after splitting
    private void updateChildParents(long blockId)
            throws IOException {

        BTreeNode node = file.readNode(blockId);

        if (node.isLeaf()) {
            return;
        }

        for (int i = 0; i <= node.numKeys; i++) {

            if (node.children[i] != 0) {

                BTreeNode child = file.readNode(node.children[i]);

                child.parentId = blockId;

                file.writeNode(child);

                child = null;
            }
        }
    }

    // Search for a key in the B-Tree
    public Long search(long key) throws IOException {

        long currentId = file.getRootId();

        while (currentId != 0) {

            BTreeNode current = file.readNode(currentId);

            int i = 0;

            while (i < current.numKeys && key > current.keys[i]) {
                i++;
            }

            // Return the value if found
            if (i < current.numKeys && key == current.keys[i]) {

                return current.values[i];
            }

            // Key does not exist
            if (current.isLeaf()) {

                return null;
            }

            // Move to the appropriate child
            currentId = current.children[i];

            current = null;
        }

        return null;
    }

    // Print all key/value pairs
    public void print() throws IOException {

        traverse(null);
    }

    // Extract all key/value pairs
    public void extract(Writer writer) throws IOException {

        traverse(writer);
    }

    // Traverse the B-Tree in sorted order
    private void traverse(Writer writer) throws IOException {

        long currentId = file.getRootId();

        int position = 0;

        while (currentId != 0) {

            BTreeNode node = file.readNode(currentId);

            // Visit the next child
            if (!node.isLeaf() && position <= 2 * node.numKeys
                    && position % 2 == 0) {

                currentId = node.children[position / 2];

                position = 0;

                // Visit the next key/value pair
            } else if (position <= 2 * node.numKeys) {

                if (position % 2 == 1) {

                    int index = position / 2;

                    String pair = node.keys[index] + ","
                            + node.values[index];

                    if (writer == null) {

                        System.out.println(pair);

                    } else {

                        writer.write(pair + "\n");
                    }
                }

                position++;

                // Return to the parent node
            } else {

                long parentId = node.parentId;

                if (parentId == 0) {
                    return;
                }

                long completedId = node.blockId;

                node = null;

                BTreeNode parent = file.readNode(parentId);

                int childIndex = 0;

                while (childIndex <= parent.numKeys
                        && parent.children[childIndex] != completedId) {

                    childIndex++;
                }

                if (childIndex > parent.numKeys) {

                    throw new IOException("Invalid parent pointer.");
                }

                currentId = parentId;

                position = 2 * childIndex + 1;

                parent = null;
            }

            node = null;
        }
    }
}
