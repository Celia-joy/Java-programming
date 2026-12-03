package Threads;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class ThreadPoolMain {
    public static void main(String[] args) throws Exception {

        ExecutorService executorService = Executors.newFixedThreadPool(3);

        for (int i = 1; i < 10; i++) {
            int taskId = i;

            executorService.execute(() -> {
                System.out.println("Task " + taskId + " executed");
            });
        }

        Future<Integer> task1 = executorService.submit(() -> {
            System.out.println("Paid with Momo");
            return 700;
        });

        Future<Integer> task2 = executorService.submit(() -> {
            System.out.println("Paid with Bank");
            return 600;
        });

        int val1 = task1.get();
        int val2 = task2.get();
        int total = val1 + val2;


        System.out.println("All tasks have been executed");

        executorService.shutdown();
    }
}