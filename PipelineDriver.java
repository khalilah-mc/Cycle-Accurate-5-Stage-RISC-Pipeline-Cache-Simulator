
public class PipelineDriver {

	public static void main(String[] args) {
        System.out.println("--- STARTING 5-STAGE RISC PIPELINE SIMULATION ---");
        
        // 1. Initialize Virtual Hardware
        int[] mainMemory = new int[1024]; // 1KB of simulated RAM
        Cache l1Cache = new Cache(16);    // 16-slot Direct-Mapped Cache
        PipelineSimulator processor = new PipelineSimulator(l1Cache, mainMemory);

        // 2. Mock Program Loading
        // Let's simulate a loop that accesses a memory address multiple times
        // to demonstrate the Cache "warming up"
        mainMemory[100] = 42; // Data stored at Address 100
        
        // Program: 10 Instructions that all access Address 100
        // In a real system, these would be binary opcodes. 
        // Here, we'll simulate the flow of 10 memory-access instructions.
        int totalInstructions = 10;

        // 3. The Clock Cycle Loop
        // A 5-stage pipeline takes (Instructions + 4) cycles to finish completely
        int maxCycles = totalInstructions + 4; 
        
        for (int cycle = 1; cycle <= maxCycles; cycle++) {
            System.out.println("\n--- CLOCK CYCLE " + cycle + " ---");
            processor.runCycle(cycle <= totalInstructions ? 100 : -1); 
            // Passing -1 once we stop fetching new instructions
        }

        // 4. Final Performance Report
        System.out.println("\n==========================================");
        System.out.println("FINAL SIMULATION STATISTICS");
        System.out.println("==========================================");
        System.out.println("Total Cycles Executed: " + (maxCycles));
        System.out.println("Cache Hits: " + l1Cache.getHits());
        System.out.println("Cache Misses: " + l1Cache.getMisses());
        System.out.printf("Final L1 Cache Hit Rate: %.2f%%\n", l1Cache.getHitRate() * 100);
        
        // AMAT Calculation (Average Memory Access Time)
        // Assuming Hit Time = 1 cycle, Miss Penalty = 10 cycles
        double amat = 1 + ((1 - l1Cache.getHitRate()) * 10);
        System.out.printf("Average Memory Access Time (AMAT): %.2f cycles\n", amat);
        System.out.println("==========================================");
    }
}


