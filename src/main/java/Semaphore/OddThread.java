package Semaphore;

public class OddThread implements Runnable{

    ZeroOddEven zeroOddEven;

    OddThread(ZeroOddEven zeroOddEven)
    {
        this.zeroOddEven=zeroOddEven;
    }

    @Override
    public void run() {

        try {
            zeroOddEven.printOdd();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
