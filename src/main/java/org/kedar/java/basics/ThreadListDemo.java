package org.kedar.java.basics;

import java.util.stream.IntStream;

public class ThreadListDemo {

    public static void main(String[] args) {
        var thList = IntStream.range(0, 5)
                .mapToObj(i -> new Thread(() -> {
                    try {
                        Thread.sleep(500);
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }

                    System.out.println(i);
                }));

        thList.forEach(Thread::start);
    }
}
