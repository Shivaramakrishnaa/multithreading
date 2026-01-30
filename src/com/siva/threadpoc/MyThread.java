package com.siva.threadpoc;

public class MyThread extends Thread{
    public void run(){
        for(int i = 0; i <= 5; i++){
            System.out.println("Thread Class Running: " + i);
            try {
                Thread.sleep(200);
            }
            catch (InterruptedException e){
                e.printStackTrace();
            }
        }
    }
}
