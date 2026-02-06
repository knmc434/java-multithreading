package org.kedar.java.concurrency;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.CountDownLatch;
import java.util.stream.IntStream;

public class ProducerConsumerLatch {

    public static void main(String[] args) throws InterruptedException {
        BlockingQueue<Integer> queue = new ArrayBlockingQueue<>(5);
        int totalItems = 20;
        CountDownLatch producerLatch = new CountDownLatch(2);
        CountDownLatch consumerLatch = new CountDownLatch(2);

        IntStream.range(0, 2)
                .forEach(id -> new Thread(() -> {
                            IntStream.range(0, totalItems)
                                    .forEach(i -> {
                                        try {
                                            queue.put(i);
                                            System.out.println("Thread " + id + "Produced->" + i);
                                        } catch (InterruptedException e) {
                                            Thread.currentThread().interrupt();
                                        } finally {
                                            producerLatch.countDown();
                                            System.out.println("Producer Thread " + id + " finished");
                                        }
                                    });
                        }).start()
                );

        IntStream.range(0, 2)
                .forEach(id -> new Thread(() -> {
                    IntStream.range(0, totalItems)
                            .forEach(i -> {
                                int item = 0;
                                try {
                                    item = queue.take();
                                    System.out.println("Thread " + id + "Consumed->" + item);
                                } catch (InterruptedException e) {
                                    Thread.currentThread().interrupt();
                                } finally {
                                    consumerLatch.countDown();
                                    System.out.println("Consumer Thread " + id + "finished");
                                }

                            });
                }).start());

        producerLatch.await();
        consumerLatch.await();

        System.out.println("Finished Processing..");
    }
}
