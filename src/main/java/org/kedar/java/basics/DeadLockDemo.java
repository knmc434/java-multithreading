package org.kedar.java.basics;

public class DeadLockDemo {

    public static final Object lock2 = new Object();
    public static final Object lock1 = new Object();

    public static void main(String[] args) {
        Thread t1 = new Thread(() -> {

            synchronized (lock1) {
                System.out.println("Thread 1 holding the lock 1..");
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
                System.out.println("Thread 1 waiting for lock 2..");
                synchronized (lock2) {
                    System.out.println("Thread 1: Acquired Lock 1 & 2!");
                }
            }

        });

        Thread t2 = new Thread(() -> {

            synchronized (lock2) {
                System.out.println("Thread 2 holding the lock 2..");
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
                System.out.println("Thread 2 waiting for lock 1..");
                synchronized (lock1) {
                    System.out.println("Thread 2: Acquired Lock 1 & 2!");
                }
            }

        });

        t1.start();
        t2.start();

    }
}
