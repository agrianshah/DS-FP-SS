package dsproject;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Random;

public class Benchmark {
    private static final int[] INPUT_SIZES = {1000, 10000, 50000, 100000};
    private static final int UPDATE_COUNT = 1000;
    private static final long SEED = 2026L;

    public static void main(String[] args) throws IOException {
        String output = args.length > 0 ? args[0] : "results/benchmark_results.csv";

        File outputFile = new File(output);
        File parentDir = outputFile.getParentFile();
        if (parentDir != null && !parentDir.exists()) {
            parentDir.mkdirs();
        }

        try (FileWriter writer = new FileWriter(outputFile)) {
            writer.write("operation,data_structure,input_size,runtime_ms\n");
            for (int n : INPUT_SIZES) {
                Task[] data = generateTasks(n);
                int[] updateIds = generateUpdateIds(n);
                benchmarkImplementation(writer, new BinaryHeapTaskQueue(), data, updateIds);
                benchmarkImplementation(writer, new SortedArrayTaskQueue(), data, updateIds);
            }
        }
        System.out.println("Benchmark completed. Results saved to " + output);
    }

    private static void benchmarkImplementation(FileWriter writer, TaskPriorityQueue queue, Task[] data, int[] updateIds) throws IOException {
        long startInsert = System.nanoTime();
        for (Task task : data) queue.insert(task);
        long insertMs = elapsedMs(startInsert);
        writeRow(writer, "Insert all tasks", queue.implementationName(), data.length, insertMs);

        long startPeek = System.nanoTime();
        for (int i = 0; i < 10000; i++) queue.peekHighestPriority();
        long peekMs = elapsedMs(startPeek);
        writeRow(writer, "Peek highest priority x10000", queue.implementationName(), data.length, peekMs);

        long startUpdate = System.nanoTime();
        for (int id : updateIds) queue.updatePriority(id, 1_000_000 - id % 97);
        long updateMs = elapsedMs(startUpdate);
        writeRow(writer, "Update 1000 priorities", queue.implementationName(), data.length, updateMs);

        long startRemove = System.nanoTime();
        while (!queue.isEmpty()) queue.removeHighestPriority();
        long removeMs = elapsedMs(startRemove);
        writeRow(writer, "Remove all tasks", queue.implementationName(), data.length, removeMs);
    }

    private static Task[] generateTasks(int n) {
        Random random = new Random(SEED + n);
        Task[] tasks = new Task[n];
        for (int i = 0; i < n; i++) {
            int priority = random.nextInt(1_000_000);
            tasks[i] = new Task(i, "Generated Task " + i, priority, i);
        }
        return tasks;
    }

    private static int[] generateUpdateIds(int n) {
        Random random = new Random(SEED * 2 + n);
        int count = Math.min(UPDATE_COUNT, n);
        int[] ids = new int[count];
        for (int i = 0; i < count; i++) ids[i] = random.nextInt(n);
        return ids;
    }

    private static long elapsedMs(long startNano) {
        return Math.max(1, Math.round((System.nanoTime() - startNano) / 1_000_000.0));
    }

    private static void writeRow(FileWriter writer, String operation, String dataStructure, int inputSize, long ms) throws IOException {
        writer.write(operation + "," + dataStructure + "," + inputSize + "," + ms + "\n");
    }
}