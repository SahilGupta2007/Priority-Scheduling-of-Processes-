/**
 * Simple demonstration of Priority Scheduling using a binary-heap-based
 * priority queue specialized for {@link Process}.
 */
public class PriorityScheduler {

    /**
     * Run priority scheduling: repeatedly pick the process with
     * highest priority and "execute" it.
     */
    public void schedule(Process[] processes) {
        if (processes == null || processes.length == 0) {
            System.out.println("No processes to schedule.");
            return;
        }

        ProcessPriorityQueue queue = new ProcessPriorityQueue(processes.length);

        // Insert all processes into the priority queue.
        System.out.println("Enqueuing processes:");
        for (Process p : processes) {
            System.out.println("  Inserting: " + p);
            queue.insert(p);
        }

        // Simulate CPU scheduling by priority.
        System.out.println("\nScheduling order (highest priority first):");
        int time = 0;
        while (!queue.isEmpty()) {
            Process next = queue.extractMax();
            System.out.println("Time " + time + " -> Running: " + next);
            // In a real OS, this is where CPU burst would be executed.
            time++;
        }
    }

    public static void main(String[] args) {
        // Example set of processes
        Process[] processes = new Process[] {
                new Process(1, "P1", 3),
                new Process(2, "P2", 1),
                new Process(3, "P3", 4),
                new Process(4, "P4", 2),
                new Process(5, "P5", 4)
        };

        PriorityScheduler scheduler = new PriorityScheduler();
        scheduler.schedule(processes);
    }
}


