package Semaphore;

public class EvenThread implements Runnable{

    ZeroOddEven zeroOddEven;

    EvenThread(ZeroOddEven obj)
    {
        this.zeroOddEven=obj;
    }

    @Override
    public void run() {
        try {
            zeroOddEven.printEven();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
