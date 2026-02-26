package Semaphore;

public class MainClass {

    public static void main(String args[]) throws InterruptedException {
        ZeroOddEven z=new ZeroOddEven(5);

        Thread t1= new Thread(new ZeroThread(z));
        Thread t2= new Thread(new EvenThread(z));
        Thread t3=new Thread(new OddThread(z));

        t1.start();
        t2.start();
        t3.start();

        t1.join();
        t2.join();
        t3.join();

    }
}
