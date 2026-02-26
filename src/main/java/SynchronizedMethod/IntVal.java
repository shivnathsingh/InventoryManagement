package SynchronizedMethod;

import java.util.concurrent.atomic.AtomicInteger;

public class IntVal {

    public int val;
    public IntVal(int x)
    {
        this.val = 0;
    }

    public synchronized void add()
    {
        this.val+=1;
    }
    public synchronized void sub()
    {
        this.val-=1;
    }

}
