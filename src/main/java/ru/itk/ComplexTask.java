package ru.itk;

import java.util.concurrent.ThreadLocalRandom;

public class ComplexTask {

    private final int taskId;

    public ComplexTask(int taskId) {
        this.taskId = taskId;
    }

    public int execute() {

        System.out.println(Thread.currentThread().getName() + " started task " + taskId);

        try {

            Thread.sleep(ThreadLocalRandom.current().nextInt(1000));
            System.out.println(Thread.currentThread().getName() + " completed task " + taskId);

            return taskId * 10;

        } catch (InterruptedException e) {
            System.out.println("Thread was interrupted");
            Thread.currentThread().interrupt();
        }

        return -1;

    }

}
