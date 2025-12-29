import java.util.Arrays;

/**
 * Max-heap based priority queue for {@link Process} objects.
 * Higher priority value => scheduled first.
 */
public class ProcessPriorityQueue {
    private Process[] heap;
    private int size;

    public ProcessPriorityQueue(int capacity) {
        this.heap = new Process[capacity];
        this.size = 0;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public int size() {
        return size;
    }

    /**
     * Insert a new process into the priority queue.
     */
    public void insert(Process p) {
        ensureCapacity();
        heap[size] = p;
        siftUp(size);
        size++;
    }

    /**
     * Remove and return the highest-priority process.
     * @return process with maximum priority, or null if empty.
     */
    public Process extractMax() {
        if (size == 0) {
            return null;
        }
        Process max = heap[0];
        heap[0] = heap[size - 1];
        heap[size - 1] = null;
        size--;
        siftDown(0);
        return max;
    }

    /**
     * Get, but do not remove, the highest-priority process.
     */
    public Process peek() {
        return size == 0 ? null : heap[0];
    }

    private void ensureCapacity() {
        if (size == heap.length) {
            heap = Arrays.copyOf(heap, heap.length * 2 + 1);
        }
    }

    private void siftUp(int index) {
        while (index > 0) {
            int parent = (index - 1) / 2;
            if (compare(heap[index], heap[parent]) <= 0) {
                break;
            }
            swap(index, parent);
            index = parent;
        }
    }

    private void siftDown(int index) {
        while (true) {
            int left = 2 * index + 1;
            int right = 2 * index + 2;
            int largest = index;

            if (left < size && compare(heap[left], heap[largest]) > 0) {
                largest = left;
            }
            if (right < size && compare(heap[right], heap[largest]) > 0) {
                largest = right;
            }

            if (largest == index) {
                break;
            }

            swap(index, largest);
            index = largest;
        }
    }

    /**
     * Compare two processes according to scheduling priority.
     */
    private int compare(Process a, Process b) {
        // Delegate to Process.compareTo (higher priority wins).
        return a.compareTo(b);
    }

    private void swap(int i, int j) {
        Process tmp = heap[i];
        heap[i] = heap[j];
        heap[j] = tmp;
    }
}


