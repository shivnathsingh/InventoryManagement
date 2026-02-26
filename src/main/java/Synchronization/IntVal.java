package Synchronization;

import java.util.concurrent.atomic.AtomicInteger;

public class IntVal {

    public AtomicInteger val;
    public IntVal(int x)
    {
       val = new AtomicInteger(x);
    }

}
