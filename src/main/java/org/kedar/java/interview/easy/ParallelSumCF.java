package org.kedar.java.interview.easy;


import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadLocalRandom;

//Parallel sum using completable future
public class ParallelSumCF {

    public static void main(String[] args) {
        int size = 100_000_000;
        int[] arr = new int[size];

        //fill random values
        for (int i = 0; i < size; i++) {
            arr[i] = ThreadLocalRandom.current().nextInt(100);
        }

        //Parallel sum
        long start = System.nanoTime();
        long parallelSum = parallelSum(arr);
        long parTime = System.nanoTime() - start;
        System.out.println("Parallel Sum: " + parallelSum + " took " + ms(parTime) + " ms");
    }

    private static double ms(long seqTime) {
        return (double) seqTime / 1_000_000.0;
    }


    private static long parallelSum(int[] arr) {
        int cores = Runtime.getRuntime().availableProcessors();
        int chunk = arr.length / cores;


        //dedicated pool -recommended
        ExecutorService pool = Executors.newFixedThreadPool(cores);

        List<CompletableFuture<Long>> futures = new ArrayList<>();
        int start = 0;

        for (int i = 0; i < cores; i++) {
            int end = (i == cores - 1) ? arr.length : start + chunk;
            int s = start;
            CompletableFuture<Long> cf = CompletableFuture.supplyAsync(() -> {
                long sum = 0;
                for (int j = s; j < end; j++) {
                    sum += arr[j];
                }
                return sum;
            },pool);
            futures.add(cf);
            start = end;
        }

        long total =  futures.stream()
                .mapToLong(CompletableFuture::join)
                .sum();

        pool.shutdown();

        return total;
    }

}
