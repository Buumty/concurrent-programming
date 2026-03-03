package org.example;

public class MyThread extends Thread {
    private int delay;
    public MyThread(String name, int delay) {
        super(name);
        this.delay = delay;
    }

    @Override
    public void run() {
        for (int i = 0; i < 5; i++) {
            System.out.println(this.getName());
            try {
                sleep(delay);
            } catch (InterruptedException e) {
            }
        }
    }
}
