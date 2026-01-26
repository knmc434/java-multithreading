package org.kedar.java.basics;


/**
 *
 *try running this multiple times and see how threading behaviour
 */
public class ThreadIntro extends Thread{

    public static void main(String[] args) {
        Thread th = new ExampleThread();
        th.start();

        for(int i=0; i<300;i++) {
            System.out.print("A");
        }
    }
}

class ExampleThread extends Thread {
    @Override
    public void run() {
        for(int i=0; i<300; i++){
            System.out.print("B");
        }
    }
}
