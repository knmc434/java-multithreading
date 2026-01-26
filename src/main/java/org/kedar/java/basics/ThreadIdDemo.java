package org.kedar.java.basics;


//Get Current thread id
public class ThreadIdDemo {

    public static void main(String[] args) throws InterruptedException {

        Runnable doTask = () ->{
          long id = Thread.currentThread().getId();
            System.out.println(id);
        };

        var thBar = new Thread(doTask);
        var thFoo = new Thread(doTask);

        System.out.println("foo's id: " + thFoo.getId());
        System.out.println("bar's id: " + thBar.getId());

        thBar.start();
        thBar.join();

        thFoo.start();
        thFoo.join();
    }
}
