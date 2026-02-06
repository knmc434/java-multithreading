package org.kedar.java.basics;

public class ThreadDetachDemo {

    public static void main(String[] args) throws InterruptedException {
        var thFoo = new Thread(() -> {
            System.out.println("Foo is starting..");

            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }

            System.out.println("Foo is exiting..");
        });


        thFoo.setDaemon(true);
        thFoo.start();

        Thread.sleep(3000);
        System.out.println("Main thread is exiting..");

    }


}
