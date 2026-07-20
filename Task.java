package dsproject;

public class Task implements Comparable<Task> {
    private final int id;
    private final String title;
    private final int priority;
    private final long createdAt;

    public Task(int id, String title, int priority, long createdAt) {
        this.id = id;
        this.title = title;
        this.priority = priority;
        this.createdAt = createdAt;
    }

    public int getId() { return id; }
    public String getTitle() { return title; }
    public int getPriority() { return priority; }
    public long getCreatedAt() { return createdAt; }

    @Override
    public int compareTo(Task other) {
        int byPriority = Integer.compare(this.priority, other.priority);
        if (byPriority != 0) return byPriority;
        return Long.compare(other.createdAt, this.createdAt); // older task wins tie
    }

    @Override
    public String toString() {
        return "Task{id=" + id + ", priority=" + priority + ", title='" + title + "'}";
    }
}
