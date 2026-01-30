package com.siva.threadpoc;

public class MainThreadPoc {
    public static void main(String[] args){
        MyThread t1 = new MyThread();
        Thread t2 = new Thread(new MyRunnable());
        t1.start();
        t2.start();
        System.out.println("Main thread executed");
    }
}
