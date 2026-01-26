package org.kedar.java.basics;

public class ThreadPassArgsDemo {

    public static void main(String[] args) {
        var thFoo = new Thread(new MyThread(1, 2, "red"));
        var thBar = new Thread(new MyThread(3, 4, "blue"));

        thFoo.start();
        thBar.start();

    }

    static class MyThread implements Runnable {
        private final int a;
        private final double b;
        private final String c;

        public MyThread(int a, double b, String c) {
            this.a = a;
            this.b = b;
            this.c = c;
        }

        @Override
        public void run() {
            System.out.printf("%d  %.1f  %s %n", a, b, c);
        }
    }
}
