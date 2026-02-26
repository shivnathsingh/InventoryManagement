package Semaphore;

import java.util.concurrent.Semaphore;

public class ZeroOddEven {

    int n;
    ZeroOddEven(int n)
    {
        this.n=n;
    }

    Semaphore zero=new Semaphore(1);
    Semaphore odd= new Semaphore(0);
    Semaphore even= new Semaphore(0);



    public void printZero() throws InterruptedException {
        for(int i=0;i<n;i++)
        {
            zero.acquire();
            System.out.print(0+" ");
            if(i%2==1)
                even.release();
            else
                odd.release();
        }

    }

    public void printOdd() throws InterruptedException {
        for(int i=1;i<n;i+=2)
        {
            odd.acquire();
            System.out.print(i+" ");
            zero.release();

        }

    }
    public void printEven() throws InterruptedException {
        for(int i=2;i<n;i+=2)
        {
            even.acquire();
            System.out.print(i+" ");
            zero.release();
        }
    }
}
