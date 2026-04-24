import java.util.Arrays;

public class Cache {
	private int[] tags;    // Stores the identifier for the data
    private int[] data;    // Stores the actual cached value
    private int size;      // Number of slots in the cache
    private int hits = 0;
    private int misses = 0;

    /**
     * Constructor for a Direct-Mapped Cache
     * @param size The number of entries the cache can hold
     */
    public Cache(int size) {
        this.size = size;
        this.tags = new int[size];
        this.data = new int[size];
        
        // Initialize tags to -1 to signify an empty cache slot
        Arrays.fill(tags, -1);
    }

    /**
     * Accesses the cache using a memory address.
     * If the data is not present (Miss), it "fetches" it from Main Memory.
     */
    public int access(int address, int[] mainMemory) {
        // Direct-Mapped Logic: Index = Address % Size
        int index = address % size;
        int tag = address / size;

        // Check for a Cache Hit
        if (tags[index] == tag) {
            hits++;
            return data[index]; 
        } 
        
        // Handle a Cache Miss
        else {
            misses++;
            // Update the cache slot with new data from Main Memory
            tags[index] = tag;
            data[index] = mainMemory[address];
            return data[index];
        }
    }

    // --- GETTERS & METRICS ---

    public int getHits() {
        return hits;
    }

    public int getMisses() {
        return misses;
    }

    public double getHitRate() {
        int totalAccesses = hits + misses;
        return (totalAccesses == 0) ? 0.0 : (double) hits / totalAccesses;
    }
}
