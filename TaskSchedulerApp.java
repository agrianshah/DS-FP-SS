package dsproject;

import java.util.Scanner;

public class TaskSchedulerApp {
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        TaskPriorityQueue queue = chooseImplementation();
        int nextId = 1;
        while (true) {
            printMenu(queue);
            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1":
                    System.out.print("Task title: ");
                    String title = scanner.nextLine();
                    System.out.print("Priority number (higher = more urgent): ");
                    int priority = Integer.parseInt(scanner.nextLine());
                    queue.insert(new Task(nextId++, title, priority, System.nanoTime()));
                    System.out.println("Task added.\n");
                    break;
                case "2":
                    System.out.println("Highest priority task: " + queue.peekHighestPriority() + "\n");
                    break;
                case "3":
                    System.out.println("Completed task: " + queue.removeHighestPriority() + "\n");
                    break;
                case "4":
                    System.out.print("Task id to update: ");
                    int id = Integer.parseInt(scanner.nextLine());
                    System.out.print("New priority: ");
                    int newPriority = Integer.parseInt(scanner.nextLine());
                    System.out.println(queue.updatePriority(id, newPriority) ? "Updated.\n" : "Task not found.\n");
                    break;
                case "5":
                    System.out.println("Exiting application.");
                    return;
                default:
                    System.out.println("Invalid menu choice.\n");
            }
        }
    }

    private static TaskPriorityQueue chooseImplementation() {
        System.out.println("Choose data structure implementation:");
        System.out.println("1. Binary Heap");
        System.out.println("2. Sorted ArrayList");
        System.out.print("Choice: ");
        String choice = scanner.nextLine().trim();
        return choice.equals("2") ? new SortedArrayTaskQueue() : new BinaryHeapTaskQueue();
    }

    private static void printMenu(TaskPriorityQueue queue) {
        System.out.println("=== Emergency Task Scheduler (" + queue.implementationName() + ") ===");
        System.out.println("Current task count: " + queue.size());
        System.out.println("1. Add task");
        System.out.println("2. View highest-priority task");
        System.out.println("3. Complete highest-priority task");
        System.out.println("4. Update task priority");
        System.out.println("5. Exit");
        System.out.print("Select option: ");
    }
}
