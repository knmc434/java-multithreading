package org.kedar.java.basics;

public class ThreadJoinDemo {

    public static void main(String[] args) throws InterruptedException {


        //Example 1
        Thread th1 = new Thread(ThreadJoinDemo::doHeavyTask);

        th1.start();
        //comment join line and see the behaviour
        th1.join();

        System.out.println("Good Bye!!");
    }

    private static void doHeavyTask() {
        long sum=0;
        for(int i =0; i<2000000000; i++) sum += i;
        System.out.println("Done: total sum"+ sum);
    }
}
