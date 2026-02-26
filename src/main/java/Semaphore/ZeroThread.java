package Semaphore;

public class ZeroThread implements Runnable{

    ZeroOddEven zeroOddEven;
    ZeroThread(ZeroOddEven zeroOddEven)
    {
        this.zeroOddEven=zeroOddEven;
    }

    @Override
    public void run() {

        try {
            zeroOddEven.printZero();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
