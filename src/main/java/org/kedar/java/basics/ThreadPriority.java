package org.kedar.java.basics;

public class ThreadPriority {

    public static void main(String[] args) {
        var th1 = new Thread(()-> System.out.println("Running thread 1.."));
        var th2 = new Thread(()-> System.out.println("Running thread 2.."));

        th1.setPriority(Thread.MAX_PRIORITY);
        th2.setPriority(Thread.MIN_PRIORITY);

        th1.start();th2.start();
    }
}
