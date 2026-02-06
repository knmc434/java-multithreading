package org.kedar.java.concurrency;


import java.util.ArrayDeque;
import java.util.Queue;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

//implementation of producer and consumer
//m-> no. of producers, n-> no. of consumers
public class ProducerConsumer {

    public static void main(String[] args) throws InterruptedException {
        MyBlockingQueue<Integer> queue = new MyBlockingQueue<>(3);

        //producers
        Runnable producer = () -> {
            for (int m = 0; m < 5; m++) {
                int id = m;
                try {
                    queue.put(id);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
                //System.out.println("Producing value" + id);
            }
        };

        //consumers
        Runnable consumer = () -> {
            for (int n = 0; n < 5; n++) {
                int id = n;
                try {
                    id = queue.take();
                    //System.out.println("consuming value" + id);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        };

        for (int i = 0; i < 3; i++) {
            new Thread(producer).start();
            new Thread(consumer).start();
        }

    }


    static class MyBlockingQueue<T> {

        private final Queue<T> queue = new ArrayDeque<>();
        private final int capacity;

        private final ReentrantLock lock = new ReentrantLock();
        private final Condition notFull = lock.newCondition();
        private final Condition notEmpty = lock.newCondition();

        MyBlockingQueue(int capacity) {
            this.capacity = capacity;
        }

        public void put(T item) throws InterruptedException {

            lock.lock();
            try {
                while (queue.size() == capacity) {
                    System.out.println("Queue full..producer waiting..");
                    notFull.await();
                }
                queue.add(item);
                System.out.println("Produced value.." + item);
                notEmpty.signalAll();
            } finally {
                lock.unlock();
            }
        }

        public T take() throws InterruptedException {
            lock.lock();
            try {
                while (queue.isEmpty()) {
                    System.out.println("Queue is empty..Consumer waiting..");
                    notEmpty.await();
                }

                T item = queue.remove();
                System.out.println("Consumed value.." + item);
                notFull.signalAll();

                return item;
            } finally {
                lock.unlock();
            }
        }

    }
}

