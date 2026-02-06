package org.kedar.java.executors;

import java.util.List;
import java.util.concurrent.*;
import java.util.stream.IntStream;

public class ExecutorDemo {

    public static void main(String[] args) throws InterruptedException, ExecutionException {
        example1();
        example2Future();
        exampleInvokeAll();
    }

    private static void exampleInvokeAll() throws InterruptedException, ExecutionException {
        final int NUM_THREADS = 2;
        final int NUM_TASKS = 5;

        ExecutorService executor = Executors.newFixedThreadPool(NUM_THREADS);

        var todo = IntStream.range(0, NUM_TASKS)
                .mapToObj(i -> (Callable<Integer>) () -> getSqRt(i))
                .toList();

        System.out.println("Begin to submit all tasks");

        var lstTask = executor.invokeAll(todo);

        System.out.println("All tasks are submitted");
        executor.shutdown();
        for (Future<Integer> task : lstTask) {
            System.out.println(task.get());
        }

    }

    private static void example2Future() throws ExecutionException, InterruptedException {

        ExecutorService executor = Executors.newSingleThreadExecutor();
        Future<Integer> task = executor.submit(() -> getSqRt(7));
        //Blocking
        Integer result = task.get();
        System.out.println("Future example:" + result);
        executor.shutdown();
    }

    private static Integer getSqRt(int i) {
        return i * i;
    }

    private static void example1() throws InterruptedException {

        final int NUM_THREADS = 2;
        final int NUM_TASKS = 5;

        ExecutorService executor = Executors.newFixedThreadPool(NUM_THREADS);

        IntStream.range(0, NUM_TASKS)
                .forEach(i -> {
                    executor.submit(() -> {
                        char nameTask = (char) (i + 'A');
                        System.out.printf(Thread.currentThread().getName() + ":- Task " + nameTask + " is started%n");
                        try {
                            Thread.sleep(2000);
                        } catch (InterruptedException e) {
                        }

                        System.out.printf(Thread.currentThread().getName() + ":-Task " + nameTask + " is completed%n");
                    });
                });

        executor.shutdown();
        System.out.println("All tasks are submitted");

        executor.awaitTermination(20, TimeUnit.SECONDS);

        System.out.println("All tasks are completed");
    }
}
