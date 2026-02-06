package org.kedar.java.concurrency;


import java.util.concurrent.*;
import java.util.stream.IntStream;

//Producer consumer infinite with poison pill
public class ProducerConsumerInfinite {

    private static final int POISON_PILL = -1;
    private static volatile boolean running = true;

    public static void main(String[] args) throws InterruptedException {
        BlockingQueue<Integer> queue = new ArrayBlockingQueue<>(5);
        ExecutorService executor = Executors.newFixedThreadPool(4);

        int producers = 2;
        int consumers = 2;

        IntStream.range(0, producers)
                .forEach(id ->
                        executor.submit(() -> {
                            int count = 0;
                            try {
                                while (running) {
                                    int item = id * 1000 + count++;
                                    queue.put(item);
                                    System.out.println("produced=>" + item);
                                    Thread.sleep(100);
                                }
                                queue.put(POISON_PILL);
                                System.out.println("Producer:" + id + "stopped");
                            } catch (InterruptedException ignored) {

                            }

                        }));

        IntStream.range(0, consumers)
                .forEach(id -> executor.submit(() -> {
                    try {
                        while (true) {
                            int item = queue.take();

                            if (item == POISON_PILL) {
                                queue.put(POISON_PILL);
                                System.out.println("Consumer" + id + "exiting");
                                break;
                            }
                            System.out.println("Consumer " + id + " consumed: " + item);
                            Thread.sleep(150);
                        }
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                }));

        Thread.sleep(5000);

        System.out.println("==stopping producers==");
        running = false;

        executor.shutdown();
        executor.awaitTermination(10, TimeUnit.SECONDS);
    }

}
