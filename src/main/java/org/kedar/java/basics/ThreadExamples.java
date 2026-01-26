package org.kedar.java.basics;

public class ThreadExamples {
    public static void main(String[] args) {
        //1.extends thread
        Thread th1 = new Example1Thread();
        th1.start();

        //2. implements Runnable
        Thread th2 = new Thread(new ExampleRunnable());
        th2.start();

        //3. anonymous subclass
        var th3 = new Thread() {
            @Override
            public void run() {
                System.out.println("Hello from anonymous class thread");
            }
        };
        th3.start();

        //4: implements with runnable lambda
        Runnable doTask = () -> System.out.println("Hello from runnable lambda example:"+Thread.currentThread().getName());
        var th4 = new Thread(doTask);
        var th5 = new Thread(doTask);
        th4.start();
        th5.start();

        //5: function delegation via lambdas
        var th6 = new Thread(ThreadExamples::doTask);
        th6.start();

        //6: self reference
        var th = new Thread("Lorem") {
            @Override
            public void run() {
                Thread myself = Thread.currentThread(); // th is myself

                System.out.println("My name is " + this.getName()); // or myself.getName()
                System.out.println("My self is " + myself);
                System.out.println(myself==this);
            }
        };

        th.start();
    }

    private static void doTask() {
        System.out.println("Hello from lamdba delegation method");
    }
    static class Example1Thread extends Thread {
        @Override
        public void run() {
            System.out.println("Hello from Example Thread 1");
        }
    }

    static class ExampleRunnable implements Runnable {

        @Override
        public void run() {
            System.out.println("Hello from example runnable");
        }
    }
}

