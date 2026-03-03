package org.example;

public class Main {
    public static void main(String[] args) {
        MyClass mc1 = new MyClass();
        MyClass mc2 = new MyClass();
        Thread thread1 = new Thread(mc1, "Pierwszy");
        Thread thread2 = new Thread(mc2, "Drugi");
        thread1.start();
        thread2.start();
    }
}