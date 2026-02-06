package org.kedar.java.concurrency;


import javax.print.attribute.standard.MediaSize;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.ThreadLocalRandom;

//supports multiple producers and consumers
public class ProducerConsumerBasic {

    public static void main(String[] args) {
        SharedBuffer<Integer> buffer = new SharedBuffer<>(5);

        int PRODUCERS = 3;
        int CONSUMERS = 1;
        int ITEMS_PER_PRODUCER = 5;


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
            for (int n = 0; n < 15; n++) {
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

    public static class SharedBuffer<T> {
        private final Queue<T> queue = new LinkedList<>();
        private final int capacity;

        public SharedBuffer(int capacity) {
            this.capacity = capacity;
        }

        public void produce(T item) throws InterruptedException {
            String name = Thread.currentThread().getName();
            synchronized (this) {
                while (queue.size() == capacity) {
                    System.out.println(name + " waiting (FULL)");
                    wait();
                }
                queue.add(item);
                System.out.println(name + " produced ->" + item);
                notifyAll();
            }
        }

        public T consume() throws InterruptedException {
            String name = Thread.currentThread().getName();
            synchronized (this) {
                while (queue.isEmpty()) {
                    System.out.println(Thread.currentThread().getName() + " waiting (EMPTY)");
                    wait();
                }
                T item = queue.poll();
                System.out.println(name + " consumed ->" + item);
                notifyAll();
                return item;
            }
        }

        public List<T> batchConsumer(int batchSize) throws InterruptedException {
            synchronized (this) {
                while (queue.size() < batchSize) {
                    System.out.println(Thread.currentThread().getName() + " waiting (EMPTY)");
                    wait();
                }

                /**
                 * or keep => while(queue.isEmpty())
                 *  use Math.min(batchSize, queue.size())
                 * to find the return count
                 */

                List<T> result = new ArrayList<>(batchSize);


                for (int i = 0; i < batchSize; i++) {
                    result.add(queue.poll());
                }

                notifyAll();
                return result;
            }
        }
    }
}
