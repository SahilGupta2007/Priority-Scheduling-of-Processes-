public class Process implements Comparable<Process> {
    private final int pid;
    private final String name;
    private final int priority;

    public Process(int pid, String name, int priority) {
        this.pid = pid;
        this.name = name;
        this.priority = priority;
    }

    public int getPid() {
        return pid;
    }

    public String getName() {
        return name;
    }

    public int getPriority() {
        return priority;
    }

    @Override
    public int compareTo(Process other) {
        // Higher priority value means higher scheduling priority.
        // If equal, break ties using lower PID first.
        if (this.priority != other.priority) {
            return Integer.compare(this.priority, other.priority);
        }
        return Integer.compare(other.pid, this.pid);
    }

    @Override
    public String toString() {
        return "Process{" +
                "pid=" + pid +
                ", name='" + name + '\'' +
                ", priority=" + priority +
                '}';
    }
}


