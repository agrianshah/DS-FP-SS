package dsproject;

import java.util.ArrayList;

public class SortedArrayTaskQueue implements TaskPriorityQueue {
    private final ArrayList<Task> tasks = new ArrayList<>();

    @Override
    public void insert(Task task) {
        int index = binarySearchInsertPosition(task);
        tasks.add(index, task);
    }

    @Override
    public Task peekHighestPriority() {
        if (tasks.isEmpty()) return null;
        return tasks.get(0);
    }

    @Override
    public Task removeHighestPriority() {
        if (tasks.isEmpty()) return null;
        return tasks.remove(0);
    }

    @Override
    public boolean updatePriority(int taskId, int newPriority) {
        for (int i = 0; i < tasks.size(); i++) {
            Task oldTask = tasks.get(i);
            if (oldTask.getId() == taskId) {
                tasks.remove(i);
                insert(new Task(oldTask.getId(), oldTask.getTitle(), newPriority, oldTask.getCreatedAt()));
                return true;
            }
        }
        return false;
    }

    @Override
    public int size() { return tasks.size(); }

    @Override
    public boolean isEmpty() { return tasks.isEmpty(); }

    @Override
    public String implementationName() { return "Sorted ArrayList"; }

    private int binarySearchInsertPosition(Task task) {
        int low = 0;
        int high = tasks.size();
        while (low < high) {
            int mid = (low + high) >>> 1;
            if (task.compareTo(tasks.get(mid)) > 0) {
                high = mid;
            } else {
                low = mid + 1;
            }
        }
        return low;
    }
}
