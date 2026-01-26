package org.kedar.java.interview.easy;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.*;

public class ParallelSumExecutors {

    public static void main(String[] args) throws ExecutionException, InterruptedException {
        int size = 100_000_000;
        ;
        int[] arr = new int[size];

        //fill random values
        for (int i = 0; i < size; i++) {
            arr[i] = ThreadLocalRandom.current().nextInt(100);
        }

        //sequential sum
        long start = System.nanoTime();
        long seqSum = sequentialSum(arr);
        long seqTime = System.nanoTime() - start;
        System.out.println("Sequential Sum: " + seqSum + " took " + ms(seqTime) + " ms");

        //Parallel sum
        start = System.nanoTime();
        long parallelSum = parallelSum(arr);
        long parTime = System.nanoTime() - start;
        System.out.println("Parallel Sum: " + parallelSum + " took " + ms(parTime) + " ms");


    }

    private static double ms(long seqTime) {
        return (double) seqTime / 1_000_000.0;
    }


    private static long sequentialSum(int[] arr) {
        long result = 0;
        for (int j : arr) result = j + result;
        return result;
    }

    private static long parallelSum(int[] arr) throws InterruptedException, ExecutionException {
        int cores = Runtime.getRuntime().availableProcessors();
        int chunk = arr.length / cores;
        long total = 0;


        ExecutorService executorService = Executors.newFixedThreadPool(cores);
        List<SumTask> tasks = new ArrayList<>();
        int start = 0;
        for (int i = 0; i < cores; i++) {
            int end = (i == cores - 1) ? arr.length : (start + chunk);
            SumTask task = new SumTask(arr, start, end);
            tasks.add(task);
            start = end;
        }
        List<Future<Long>> futures = executorService.invokeAll(tasks);
        for (Future<Long> future : futures) {
            total += future.get();
        }

        executorService.shutdown();

        return total;
    }

    private record SumTask(int[] arr, int start, int end) implements Callable<Long> {

        @Override
        public Long call() throws Exception {
            long result = 0;
            for (int i = start; i < end; i++) result += arr[i];
            return result;
        }
    }
}
