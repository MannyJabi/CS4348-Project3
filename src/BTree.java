
import java.io.IOException;

public class BTree {

    private final IndexFile file;

    private static final int DEGREE = 10;

    // Constructor
    public BTree(IndexFile file) {
        this.file = file;
    }

    // Insert a key and value
    public void insert(long key, long value) throws IOException {

        long rootId = file.getRootId();

        // Create a root if the tree is empty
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

        // Split the root if necessary
        prepareRoot(rootId);

        long currentId = file.getRootId();

        // Find the correct insertion location
        while (true) {

            BTreeNode current = file.readNode(currentId);

            int i = 0;

            // Find the correct key position
            while (i < current.numKeys
                    && key > current.keys[i]) {
                i++;
            }

            // Update an existing key
            if (i < current.numKeys
                    && key == current.keys[i]) {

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

            // Read the appropriate child
            BTreeNode child
                    = file.readNode(current.children[i]);

            // Split a full child
            if (child.isFull()) {

                long rightId = splitChild(current, i, child);

                child = null;

                // Update parent IDs of moved children
                updateChildParents(rightId);

                // Check the promoted key
                if (key == current.keys[i]) {

                    current.values[i] = value;
                    file.writeNode(current);
                    return;
                }

                if (key > current.keys[i]) {
                    i++;
                }
            }

            // Continue to the next node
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

        // Create a new root
        long newRootId = file.allocateBlock();

        BTreeNode newRoot
                = new BTreeNode(newRootId, 0);

        newRoot.children[0] = root.blockId;

        root.parentId = newRootId;

        // Split the old root
        long rightId = splitChild(newRoot, 0, root);

        file.setRootId(newRootId);

        root = null;
        newRoot = null;

        updateChildParents(rightId);
    }

    // Split a full child node
    private long splitChild(BTreeNode parent, int index,
            BTreeNode child) throws IOException {

        // Create the right sibling
        long rightId = file.allocateBlock();

        BTreeNode right
                = new BTreeNode(rightId, parent.blockId);

        right.numKeys = DEGREE - 1;

        // Save the middle key and value
        long middleKey = child.keys[DEGREE - 1];
        long middleValue = child.values[DEGREE - 1];

        // Move the upper half to the right node
        for (int j = 0; j < DEGREE - 1; j++) {

            right.keys[j] = child.keys[j + DEGREE];
            right.values[j] = child.values[j + DEGREE];
        }

        // Move child pointers
        if (!child.isLeaf()) {

            for (int j = 0; j < DEGREE; j++) {

                right.children[j]
                        = child.children[j + DEGREE];

                child.children[j + DEGREE] = 0;
            }
        }

        // Clear the moved keys and values
        for (int j = DEGREE - 1;
                j < BTreeNode.MAX_KEYS; j++) {

            child.keys[j] = 0;
            child.values[j] = 0;
        }

        child.numKeys = DEGREE - 1;

        // Shift the parent's child pointers
        for (int j = parent.numKeys; j > index; j--) {

            parent.children[j + 1]
                    = parent.children[j];
        }

        parent.children[index + 1] = rightId;

        // Shift the parent's keys and values
        for (int j = parent.numKeys; j > index; j--) {

            parent.keys[j] = parent.keys[j - 1];
            parent.values[j] = parent.values[j - 1];
        }

        // Promote the middle key
        parent.keys[index] = middleKey;
        parent.values[index] = middleValue;

        parent.numKeys++;

        // Save all three nodes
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

                BTreeNode child
                        = file.readNode(node.children[i]);

                child.parentId = blockId;

                file.writeNode(child);

                child = null;
            }
        }
    }
}
