package org.kedar.java.concurrency;

import java.util.LinkedList;
import java.util.Queue;
import java.util.concurrent.Semaphore;
import java.util.concurrent.ThreadLocalRandom;

public class ProducerConsumerSemaphore {

    public static void main(String[] args) {

        SharedBufferSemaphore buffer = new SharedBufferSemaphore(5);
        int PRODUCERS = 2;
        int CONSUMERS = 2;
        int ITEMS_PER_PRODUCER = 10;


        //producers
        Runnable producer = () -> {
            for (int m = 0; m < ITEMS_PER_PRODUCER; m++) {
                int item = ThreadLocalRandom.current().nextInt(100);
                try {
                    buffer.produce(item);
                    Thread.sleep(200);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }

            }
        };

        //consumers
        Runnable consumer = () -> {
            // change the n size accordingly how many items are produced. if it's less, consumer gets blocked
            for (int n = 0; n < 10; n++) {
                try {
                    int item = buffer.consume();
                    Thread.sleep(200);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        };
        for (int i = 0; i < PRODUCERS; i++) new Thread(producer, "Producer-" + i).start();
        for (int i = 0; i < CONSUMERS; i++) new Thread(consumer, "Consumer-" + i).start();
    }


    static class SharedBufferSemaphore {
        private final Queue<Integer> queue = new LinkedList<>();

        private final Semaphore empty;
        private final Semaphore full;
        private final Semaphore mutex;

        public SharedBufferSemaphore(int capacity) {
            this.empty = new Semaphore(capacity);
            this.full = new Semaphore(0);
            this.mutex = new Semaphore(1);
        }

        public void produce(int item) throws InterruptedException {
            String name = Thread.currentThread().getName();
            empty.acquire();
            mutex.acquire();

            queue.add(item);
            System.out.println(name + "Produced -> " + item);

            mutex.release();
            full.release();
        }

        public int consume() throws InterruptedException {
            String name = Thread.currentThread().getName();
            full.acquire();
            mutex.acquire();

            int item = queue.poll();
            System.out.println(name + " Consumed <-" + item);

            mutex.release();
            empty.release();
            return item;
        }
    }
}
