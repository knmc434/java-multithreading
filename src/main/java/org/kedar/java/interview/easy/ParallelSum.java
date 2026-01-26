package org.kedar.java.interview.easy;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;
import java.util.stream.Collectors;

import static java.lang.Math.*;

/**
 * GOAL: Compute the sum of a large array in parallel using multiple threads.
 * int[] arr = new int[1_000_000];
 * ""
 * Divide array into four equal chunks
 * each thread should compute partial sum of its chunk
 * store results somewhere,combine partial sum
 * print final sum
 * ""
 * CONSTRAINTS - you cannot use synchronized, Atomic Integer and locks.
 *
 */
public class ParallelSum {

    private static long ms(long nanos) {
        return nanos / 1_000_000;
    }

    public static void main(String[] args) throws InterruptedException {
        int size = 100_000_000;
        int[] arr = new int[size];

        //fill random numbers in array
        for (int i = 0; i < arr.length; i++) {
            arr[i] = ThreadLocalRandom.current().nextInt(100);
        }


        //sequential sum
        long start = System.nanoTime();
        long seqSum = sequentialSum(arr);
        long seqTime = System.nanoTime() - start;

        System.out.println("Sequential Sum  = " + seqSum);
        System.out.println("Sequential Time = " + ms(seqTime) + " ms");


        //Parallel Sum
        start = System.nanoTime();
        long parSum = parallelSum(arr);
        long parTime = System.nanoTime() - start;

        System.out.println("Parallel sum = " + parSum);
        System.out.println("Parallel Time = " + ms(parTime) + "ms");

        //-----------------speedup------------------
        double speedup = (double) seqTime / parTime;
        System.out.printf("Speedup = %.2fx%n", speedup);

    }

    private static long parallelSum(int[] arr) throws InterruptedException {
        int totalParallelSum;
        //Parallel Sum
        int cores = Runtime.getRuntime().availableProcessors();

        System.out.println("using threads = " + cores);

        int chunk = arr.length / cores;

        List<SumTask> tasks = new ArrayList<>();
        List<Thread> threads = new ArrayList<>();


        int start = 0;


        for (int i = 0; i < cores; i++) {

            int end = (i == cores - 1) ? arr.length : start + chunk;

            SumTask sumTask = new SumTask(arr, start, end);
            Thread th = new Thread(sumTask);

            tasks.add(sumTask);
            threads.add(th);
            start = end;
        }

        for(Thread th: threads) th.start();

        for(Thread th: threads) th.join();

        //combine results
        return tasks.stream().mapToLong(SumTask::getResult).sum();

    }

    private static long sequentialSum(int[] array) {
        long result = 0;
        for (int i = 0; i < array.length; i++) {
            //result += array[i];
            // make it compute heavy to see  parallel threads in action
           result+= (long) (sqrt(array[i]) * log(array[i] + 1));
        }
        return result;
    }

    static class SumTask implements Runnable {
        private final int[] array;
        private final int start;
        private final int end;
        private long result;

        SumTask(int[] array, int first, int last) {
            this.array = array;
            this.start = first;
            this.end = last;
        }

        public long getResult() {
            return result;
        }


        @Override
        public void run() {
            for (int i = start; i < end; i++) {
                //result += array[i];
                result+= (long) (sqrt(array[i]) * log(array[i] + 1));
            }
        }
    }

}
