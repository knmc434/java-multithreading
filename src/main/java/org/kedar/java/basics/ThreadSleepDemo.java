package org.kedar.java.basics;

public class ThreadSleepDemo {

    public static void main(String[] args) throws InterruptedException {
        var thFoo = new Thread(()->{
            System.out.println("foo is Sleeping");
            try {
                Thread.sleep(3000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            System.out.println("foo wakes up");
        });

        thFoo.start();
        thFoo.join();

        System.out.println("Good Bye");
    }
}
