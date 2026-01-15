class MyThread extends Thread {
    @Override
    public void run() {
        try {
            Thread.sleep(5000); // Sleep for 5 second
            System.out.println("Thread is running...");
        } catch (InterruptedException e) {
            System.out.println("Thread was interrupted...");
        }
    }
}

class MyRunnable implements Runnable {
    @Override
    public void run() {
        System.out.println("Naitik is running...");
    }
}

public class threads {
    public static void main(String[] args) {
        System.out.println("hello");

        MyThread t = new MyThread();
        Thread t2 = new Thread(new MyRunnable());
        t2.start();
        t.start(); 
        try {
            t.join();  
        } catch (InterruptedException e) {
            System.out.println("Main thread was interrupted while waiting.");
        }
        t.interrupt(); 
    }
}
