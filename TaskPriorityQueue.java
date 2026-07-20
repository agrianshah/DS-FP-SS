package dsproject;

public interface TaskPriorityQueue {
    void insert(Task task);
    Task peekHighestPriority();
    Task removeHighestPriority();
    boolean updatePriority(int taskId, int newPriority);
    int size();
    boolean isEmpty();
    String implementationName();
}
