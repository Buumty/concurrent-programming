package org.example;

import java.util.Random;

public class MyClass implements Runnable{
    private Random random = new Random();

    @Override
    public void run() {
        for (int i = 0; i < 5; i++) {
            try {
                Thread.sleep(random.nextInt(2500) + 500);
            } catch (InterruptedException e) {

            }
            String name = Thread.currentThread().getName();
            System.out.println(name + " " + i);
        }
    }
}
