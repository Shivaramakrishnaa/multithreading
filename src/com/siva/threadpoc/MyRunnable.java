package com.siva.threadpoc;

public class MyRunnable implements Runnable {
    public void run() {
        for (int i = 1; i <= 5; i++){
            System.out.println("Runnable Running: " + i);
            try{
                Thread.sleep(200);
            }
            catch (InterruptedException e){
                e.printStackTrace();
            }
        }
    }
}
