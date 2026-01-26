package org.kedar.java.basics;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Consumer;

public class ThreadReturnDemo {

    public static void main(String[] args) throws InterruptedException, ExecutionException {
        SumTask task = new SumTask(2, 4);
        var th1 = new Thread(task);
        th1.start();
        th1.join();

        System.out.println("Option 1=" + task.getResult());


        //Option 2: use shared container
        AtomicInteger result = new AtomicInteger();

        var th2 = new Thread(() -> result.set(2 + 3));
        th2.start();
        th2.join();
        System.out.println("Option 2=" + result);

        //Option 3: Callback (very clean pattern)
        Consumer<Integer> callback = r -> System.out.println("Option 3=" + r);

        Runnable rn = () -> {
            int res = 10+20;
            callback.accept(res);
        };

        new Thread(rn).start();

        //Optional 4: Use FutureTask(Runnable+Result)
        Callable<Integer> callable = () -> 10+20;
        var futureTask = new FutureTask<>(callable);
        new Thread(futureTask).start();

        System.out.println(futureTask.get());

    }

    static class SumTask implements Runnable {

        private final int a;
        private final int b;
        private int sum;

        SumTask(int a, int b) {
            this.a = a;
            this.b = b;
        }


        public int getResult() {
            return sum;
        }

        @Override
        public void run() {
            sum = a + b;
        }
    }
}
