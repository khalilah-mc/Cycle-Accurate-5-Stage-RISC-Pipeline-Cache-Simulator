
public class PipelineSimulator {
	    private Cache cache;
	    private int[] mainMemory;
	    
	    // Pipeline Latches (Storing what instruction is in what stage)
	    private int if_id = -1, id_ex = -1, ex_mem = -1, mem_wb = -1;

	    public PipelineSimulator(Cache cache, int[] mainMemory) {
	        this.cache = cache;
	        this.mainMemory = mainMemory;
	    }

	    public void runCycle(int nextAddress) {
	        // Instructions move through the stages from back to front
	        writeBack();
	        memoryAccess();
	        execute();
	        decode();
	        fetch(nextAddress);
	    }

	    private void fetch(int address) {
	        if_id = address;
	        if (address != -1) System.out.println("[IF]  Fetching Instruction at Addr: " + address);
	    }

	    private void decode() {
	        id_ex = if_id;
	        if (id_ex != -1) System.out.println("[ID]  Decoding Operands for Addr: " + id_ex);
	    }

	    private void execute() {
	        ex_mem = id_ex;
	        if (ex_mem != -1) System.out.println("[EX]  Performing ALU Logic for Addr: " + ex_mem);
	    }

	    private void memoryAccess() {
	        mem_wb = ex_mem;
	        if (mem_wb != -1) {
	            System.out.print("[MEM] Accessing Cache for Addr: " + mem_wb);
	            int data = cache.access(mem_wb, mainMemory);
	            System.out.println(" -> Data Found: " + data);
	        }
	    }

	    private void writeBack() {
	        if (mem_wb != -1) {
	            System.out.println("[WB]  Writing result back to Register File.");
	        }
	    }
	}

