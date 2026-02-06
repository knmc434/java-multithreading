package org.kedar.java.basics;

import java.util.stream.IntStream;

public class SynchronizedDemo {

    public static void main(String[] args) throws InterruptedException {
        final int NUM_THREADS = 16;

        var threads = IntStream.range(0, NUM_THREADS).mapToObj(i -> new Worker()).toList();

        for(Thread th:threads) th.start();

        for(Thread th: threads) th.join();

        System.out.println("counter = " + Worker.counter);
    }

    private static class Worker extends Thread {

        public static int counter = 0;

        @Override
        public void run() {
            increment();

        }

        //synchronised on static -> synchronized(worker.class)
        //synchronized on instance -> synchronized(this)
        //need to be careful
        private static synchronized void increment() {
            for (int i = 0; i < 1000; i++) {
                ++counter;
            }
        }
    }
}
