package org.kedar.java.concurrency;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;

public class ProducerConsumerInfiniteDaemon {

    public static void main(String[] args) throws InterruptedException {
        BlockingQueue<Integer> queue = new ArrayBlockingQueue<>(5);

        Thread producer = new Thread(() -> {
            int count = 0;
            try {
                while (true) {
                    queue.put(count++);
                    System.out.println("Produced->" + count);
                    Thread.sleep(100);
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });


        Thread consumer = new Thread(() -> {
            while (true) {
                try {
                    Integer item = queue.take();
                    System.out.println("Consumed->" + item);
                    Thread.sleep(150);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        });

        producer.setDaemon(true);
        consumer.setDaemon(true);

        producer.start();
        consumer.start();

        System.out.println("Running for 5 Seconds..");
        Thread.sleep(5000);
        System.out.println("Main Thread exiting..Deamon threads will be  terminated");
    }
}
