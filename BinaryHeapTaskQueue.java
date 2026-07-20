package dsproject;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class BinaryHeapTaskQueue implements TaskPriorityQueue {
    private final ArrayList<Task> heap = new ArrayList<>();
    private final Map<Integer, Integer> positions = new HashMap<>();

    @Override
    public void insert(Task task) {
        heap.add(task);
        positions.put(task.getId(), heap.size() - 1);
        siftUp(heap.size() - 1);
    }

    @Override
    public Task peekHighestPriority() {
        if (heap.isEmpty()) return null;
        return heap.get(0);
    }

    @Override
    public Task removeHighestPriority() {
        if (heap.isEmpty()) return null;
        Task result = heap.get(0);
        Task last = heap.remove(heap.size() - 1);
        positions.remove(result.getId());
        if (!heap.isEmpty()) {
            heap.set(0, last);
            positions.put(last.getId(), 0);
            siftDown(0);
        }
        return result;
    }

    @Override
    public boolean updatePriority(int taskId, int newPriority) {
        Integer i = positions.get(taskId);
        if (i == null) return false;
        Task oldTask = heap.get(i);
        Task newTask = new Task(oldTask.getId(), oldTask.getTitle(), newPriority, oldTask.getCreatedAt());
        heap.set(i, newTask);
        if (newTask.compareTo(oldTask) > 0) siftUp(i);
        else siftDown(i);
        return true;
    }

    @Override
    public int size() { return heap.size(); }

    @Override
    public boolean isEmpty() { return heap.isEmpty(); }

    @Override
    public String implementationName() { return "Binary Heap"; }

    private void siftUp(int index) {
        while (index > 0) {
            int parent = (index - 1) / 2;
            if (heap.get(index).compareTo(heap.get(parent)) <= 0) break;
            swap(index, parent);
            index = parent;
        }
    }

    private void siftDown(int index) {
        int size = heap.size();
        while (true) {
            int left = index * 2 + 1;
            int right = index * 2 + 2;
            int largest = index;
            if (left < size && heap.get(left).compareTo(heap.get(largest)) > 0) largest = left;
            if (right < size && heap.get(right).compareTo(heap.get(largest)) > 0) largest = right;
            if (largest == index) break;
            swap(index, largest);
            index = largest;
        }
    }

    private void swap(int a, int b) {
        Task temp = heap.get(a);
        heap.set(a, heap.get(b));
        heap.set(b, temp);
        positions.put(heap.get(a).getId(), a);
        positions.put(heap.get(b).getId(), b);
    }
}
