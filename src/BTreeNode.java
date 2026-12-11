
public class BTreeNode {

    // B-Tree constants
    public static final int DEGREE = 10;
    public static final int MAX_KEYS = 19;
    public static final int MAX_CHILDREN = 20;

    // Node information
    long blockId;
    long parentId;
    int numKeys;

    // Arrays for keys, values, and child pointers
    long[] keys;
    long[] values;
    long[] children;

    // Constructor for a new node
    public BTreeNode(long blockId, long parentId) {

        this.blockId = blockId;
        this.parentId = parentId;
        this.numKeys = 0;

        // Initialize the arrays
        keys = new long[MAX_KEYS];
        values = new long[MAX_KEYS];
        children = new long[MAX_CHILDREN];
    }

    // Check if the node is full
    public boolean isFull() {
        return numKeys == MAX_KEYS;
    }

    // Check if the node is a leaf
    public boolean isLeaf() {
        return children[0] == 0;
    }
}
