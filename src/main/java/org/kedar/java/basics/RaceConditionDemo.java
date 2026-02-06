package org.kedar.java.basics;

public class RaceConditionDemo {

    private int count = 0;


    //fix add synchronized here
    private synchronized void increment() {
        count++;
    }

    public static void main(String[] args) throws InterruptedException {

        RaceConditionDemo demo = new RaceConditionDemo();

        var th1 = new Thread(() -> {
            for (int i = 0; i < 1000; i++) {
                demo.increment();
            }
        });

        var th2 = new Thread(() -> {
            for (int i = 0; i < 1000; i++) {
                demo.increment();
            }
        });

        th1.start();
        th2.start();


        th1.join();
        th2.join();

        System.out.println("Final count:" + demo.count);


    }
}
