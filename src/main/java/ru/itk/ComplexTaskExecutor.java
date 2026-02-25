package ru.itk;

import java.util.concurrent.*;
import java.util.ArrayList;
import java.util.List;

public class ComplexTaskExecutor {

    private final int numberOfTasks;

    public ComplexTaskExecutor(int numberOfTasks) {
        this.numberOfTasks = numberOfTasks;
    }

    public void executeTasks(int numberOfTasks) {

        ExecutorService executorService = Executors.newFixedThreadPool(numberOfTasks);
        List<Integer> results = new ArrayList<>();

        CyclicBarrier barrier = new CyclicBarrier(numberOfTasks + 1);

        try {

            for (int i = 0; i < numberOfTasks; i++) {

                final int taskId = i;

                executorService.submit(() -> {

                    try {

                        ComplexTask task = new ComplexTask(taskId);
                        int result = task.execute();

                        synchronized (results) {
                            results.add(result);
                        }

                        barrier.await();

                    } catch (InterruptedException | BrokenBarrierException e) {
                        System.out.println("Thread was interrupted");
                        Thread.currentThread().interrupt();
                    }

                });

            }

            barrier.await();
            combineResults(results);

        } catch (InterruptedException | BrokenBarrierException e) {
            System.out.println("Thread was interrupted");
            Thread.currentThread().interrupt();
        } finally {
            executorService.shutdown();
        }

    }

    private void combineResults(List<Integer> results) {

        int sum = 0;

        synchronized (results) {

            for (int result : results) {
                sum += result;
            }

        }

        System.out.println("\nCombined sum: " + sum);

    }

}