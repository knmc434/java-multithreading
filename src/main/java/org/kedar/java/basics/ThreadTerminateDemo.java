package org.kedar.java.basics;

import java.util.concurrent.atomic.AtomicBoolean;

/**
 * Thread Interrupt- less likely a kill switch - more likely a polite persistent tap on shoulder, graceful saftey first alternative
 * Thread is Blocked -> blocking method immediately throw an exception
 * Thread is busy working -> sets interrupted flag to true, thread keeps running but it is now marked
 *
 */
public class ThreadTerminateDemo {

    public static void main(String[] args) throws InterruptedException {

        //Using sleep..
        var th = new Thread(() -> {
            System.out.println("Worker..I am going for along sleep..");

            try {
                Thread.sleep(10000);
                System.out.println("Worker..I woke from sleep naturally..");
            } catch (InterruptedException e) {
                System.out.println("Worker..I was interrupted while sleeping! exiting");
                return;// magic happens here..stop the thread
            }
        });

        th.start();

        Thread.sleep(1000);
        System.out.println("Main.. Interrupting the worker now..");
        th.interrupt();

        //Using atomic boolean- is an overkill.
        //volatile is enough. volatile for  visibility and atomic for atomic updates or cas operations.
        //however volatile is tricky to work with lamdbas, as the variable should be declared as final or effectively final.
        var flagStop = new AtomicBoolean(false);

        var th1 = new Thread(() -> {
            while (true) {

                if (flagStop.get()) {
                    System.out.println("Worker: Stopped");
                    break;
                }
                System.out.println("Atomic Boolean Wroker: Running....");
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                }
            }
        });

        th1.start();

        Thread.sleep(3000);
        System.out.println("Main: Stopping Worker..");
        flagStop.set(true);


        //final better version, instant stop -> use interrupt and variable
        AtomicBoolean stop = new AtomicBoolean(false);

        var th2 = new Thread(() -> {
            while (!stop.get() && !Thread.currentThread().isInterrupted()) {
                try {
                    System.out.println("Worker..Running");
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    break;
                }
            }
        });

        th2.start();

        Thread.sleep(3000);
        stop.set(true);
        th2.interrupt();
    }
}
