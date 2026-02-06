package org.kedar.java.concurrency;

import java.util.SortedMap;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

public class ReentrantLockDemo {

    public static void main(String[] args) throws InterruptedException {

        Counter counter = new Counter();
        Thread th1 = new Thread(() -> {
            for (int i = 0; i < 10000; i++)
                counter.increment();
        });
        Thread th2 = new Thread(() -> {
            for (int i = 0; i < 10000; i++)
                counter.decrement();
        });
        th1.start();
        th2.start();


        th1.join();
        th2.join();

        System.out.println("Counter value" + counter.get());
    }
}

class Counter {
    private final ReentrantLock lock = new ReentrantLock();
    private final Condition notZero = lock.newCondition();
    private int counter = 0;

    public void increment() {
        lock.lock();
        try {
            counter++;
            notZero.signal();//wake one waiting thread
        } finally {
            lock.unlock();
        }
    }

    public void decrement() {
        lock.lock();
        try {
            while (counter == 0) {
                notZero.await();
            }
            counter--;
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        } finally {
            lock.unlock();
        }
    }

    public int get() {
        lock.lock();
        try {
            return counter;
        } finally {
            lock.unlock();
        }
    }
}
